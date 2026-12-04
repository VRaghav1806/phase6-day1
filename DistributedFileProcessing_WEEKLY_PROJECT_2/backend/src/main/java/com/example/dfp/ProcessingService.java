package com.example.dfp;
import org.springframework.stereotype.Service;
import jakarta.annotation.PreDestroy;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

@Service
public class ProcessingService {
 public static class Job {
  public final String id=UUID.randomUUID().toString(), name, operation;
  public volatile String status="QUEUED", error="";
  public final int total;
  public final AtomicInteger completed=new AtomicInteger();
  public final ConcurrentMap<String,Integer> workers=new ConcurrentHashMap<>();
  volatile String result="";
  Job(String name,String operation,int total){this.name=name;this.operation=operation;this.total=total;}
  public int getProgress(){return completed.get()*100/total;}
 }
 private final Map<String,Job> jobs=new ConcurrentHashMap<>();
 private final ExecutorService coordinator=Executors.newSingleThreadExecutor();
 private final AtomicInteger sequence=new AtomicInteger();
 private final ExecutorService pool=Executors.newFixedThreadPool(4,r->new Thread(r,"Worker-"+sequence.incrementAndGet()));
 private static final Pattern WORD=Pattern.compile("\\S+");
 public Job submit(String name,String operation,String text){
  if(!Set.of("UPPERCASE","LOWERCASE","WORD_COUNT").contains(operation)) throw new IllegalArgumentException("Invalid operation");
  // Split only at whitespace to preserve words and original formatting.
  List<String> chunks=new ArrayList<>(); int start=0;
  while(start<text.length()) {int end=Math.min(start+4096,text.length()); while(end<text.length()&&!Character.isWhitespace(text.charAt(end)))end++; chunks.add(text.substring(start,end));start=end;}
  if(chunks.isEmpty())chunks.add("");
  Job job=new Job(name,operation,chunks.size());jobs.put(job.id,job);
  coordinator.submit(()->run(job,chunks));return job;
 }
 private void run(Job job,List<String> chunks){
  job.status="PROCESSING";
  try {
   List<Future<String>> futures=new ArrayList<>();
   for(String chunk:chunks) futures.add(pool.submit(()->{
    String output=switch(job.operation){case "UPPERCASE"->chunk.toUpperCase(Locale.ROOT);case "LOWERCASE"->chunk.toLowerCase(Locale.ROOT);default->Long.toString(WORD.matcher(chunk).results().count());};
    job.workers.merge(Thread.currentThread().getName(),1,Integer::sum);job.completed.incrementAndGet();return output;
   }));
   StringBuilder result=new StringBuilder();long count=0;
   for(Future<String> future:futures){String value=future.get();if(job.operation.equals("WORD_COUNT"))count+=Long.parseLong(value);else result.append(value);}
   job.result=job.operation.equals("WORD_COUNT")?"Total words: "+count:result.toString();job.status="COMPLETED";
  }catch(Exception e){job.error="Processing failed";job.status="FAILED";if(e instanceof InterruptedException)Thread.currentThread().interrupt();}
 }
 public Collection<Job> list(){return jobs.values();}
 public Job find(String id){return jobs.get(id);}
 @PreDestroy public void shutdown(){coordinator.shutdownNow();pool.shutdownNow();}
}
