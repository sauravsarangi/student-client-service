package com.example.saurav.controller;

import com.example.saurav.model.Student;
import com.example.saurav.service.StudentApiClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class StudentProxyController {

    private final StudentApiClient client;

    public StudentProxyController(StudentApiClient client) {
        this.client = client;
    }

    /**
     * This endpoint itself streams results to whoever calls the client-service.
     * We use NDJSON here too, so caller receives students as they arrive.
     */
    @GetMapping(value = "/students/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Student> streamStudentsFromDownstream() {
        return client.getAllStudentsAsStream();
    }

    /**
     * This endpoint returns Mono<Student> - one student.
     */
    @GetMapping("/students/{id}")
    public Mono<Student> getStudent(@PathVariable String id) {
        return client.getStudentById(id);
    }
}
