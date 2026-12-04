# Distributed File Processing System
React 18 + Vite, Spring Boot 3.5.7, Java 21. Local simulation of a distributed processing architecture, not a multi-server cluster. No database or authentication; job history and results are in memory and reset on restart. Intended for local educational use.

## Run
Install JDK 21, Maven and Node.js 20+ (prefer 22 LTS). Open two terminals.

Terminal 1:
```
cd backend
mvn spring-boot:run
```
Terminal 2:
```
cd frontend
npm install
npm run dev
```
Open http://localhost:5173. Backend runs on port 8080. In STS import backend as Existing Maven Project and run Application.java as Spring Boot App.

## Test
Upload sample.txt and choose Word count. Expected result: Total words: 12. Try uppercase and lowercase. Upload a larger text file to observe multiple workers. Small files may finish before the dashboard refreshes and use only one worker.

## Architecture
React -> REST controller -> coordinator -> whitespace-aligned chunks -> fixed pool of 4 workers -> ordered merge -> downloadable result. Jobs are queued by a single coordinator; chunks within a job run concurrently. Supported input: UTF-8 .txt, maximum 10 MB. Long unbroken words may exceed nominal chunk size. Results preserve chunk order. No persistent storage, network workers, retries, or production security.

API: POST /api/jobs (multipart file, operation), GET /api/jobs, GET /api/jobs/{id}/result. Operations: WORD_COUNT, UPPERCASE, LOWERCASE.
