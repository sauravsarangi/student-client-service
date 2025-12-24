package com.example.saurav.service;

import com.example.saurav.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class StudentApiClient {

    private final WebClient studentWebClient;

    public StudentApiClient(WebClient studentWebClient) {
        this.studentWebClient = studentWebClient;
    }

    /**
     * Calls downstream streaming endpoint.
     * This returns Flux<Student> (many students, arriving over time).
     */
    public Flux<Student> getAllStudentsAsStream() {
        return studentWebClient.get()
                .uri("/api/students/stream")
                .retrieve()
                .bodyToFlux(Student.class);
    }

    /**
     * Calls downstream "get by id".
     * This returns Mono<Student> (0 or 1 student).
     */
    public Mono<Student> getStudentById(String id) {
        return studentWebClient.get()
                .uri("/api/students/{id}", id)
                .retrieve()
                .bodyToMono(Student.class);
    }
}
