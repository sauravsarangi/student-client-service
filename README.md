# student-client-service

`student-client-service` is a Spring Boot **WebFlux** application that acts as a **proxy** in front of `student-service`.  
It calls the downstream provider using **WebClient** (via `StudentApiClient`) and exposes client-friendly endpoints.

This service demonstrates:
- **Streaming** multiple students to the caller using a reactive `Flux<Student>` (Server-Sent Events)
- Fetching a **single student** using `Mono<Student>`
- End-to-end **non-blocking** I/O using Spring WebFlux

---

## Tech Stack

- Java 17+
- Spring Boot WebFlux
- WebClient
- Reactor (`Mono`, `Flux`)
- Maven / Gradle

---

## Endpoints

### 1) Stream students (Server-Sent Events)
**GET** `/api/students/stream`

- Returns: `Flux<Student>`
- Produces: `text/event-stream`
- Purpose: streams students to the caller **incrementally** as they arrive from the downstream `student-service`

**Why this is useful**
- The caller starts receiving students immediately
- The service does not wait to build the full list in memory before responding
- Reactive/backpressure-friendly processing

**Example (recommended for streaming)**
```bash
curl -N "http://localhost:8095/api/students/stream"


