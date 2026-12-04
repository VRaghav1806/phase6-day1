package com.example.dfp;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import java.nio.charset.*;
import java.nio.ByteBuffer;
import java.io.IOException;
import java.util.Collection;
@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins={"http://localhost:5173","http://127.0.0.1:5173"})
public class FileController {
 private final ProcessingService service;
 public FileController(ProcessingService service){this.service=service;}
 @PostMapping public ProcessingService.Job upload(@RequestParam("file") MultipartFile file,@RequestParam("operation") String operation) throws IOException {
  String name=file.getOriginalFilename();
  if(name==null||!name.toLowerCase(java.util.Locale.ROOT).endsWith(".txt"))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Only .txt files are supported");
  try {String text=StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(file.getBytes())).toString();return service.submit(name,operation,text);}
  catch(IllegalArgumentException|CharacterCodingException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid operation or UTF-8 text");}
 }
 @GetMapping public Collection<ProcessingService.Job> list(){return service.list();}
 @GetMapping("/{id}/result") public ResponseEntity<byte[]> download(@PathVariable String id){
  var job=service.find(id);if(job==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND);
  if(!job.status.equals("COMPLETED"))throw new ResponseStatusException(HttpStatus.CONFLICT);
  return ResponseEntity.ok().contentType(new MediaType("text","plain",StandardCharsets.UTF_8)).header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=processed.txt").body(job.result.getBytes(StandardCharsets.UTF_8));
 }
}
