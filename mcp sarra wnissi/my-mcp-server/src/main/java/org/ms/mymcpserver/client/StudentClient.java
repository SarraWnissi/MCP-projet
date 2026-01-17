package org.ms.mymcpserver.client;

import org.ms.mymcpserver.model.Student;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class StudentClient {

    private final WebClient webClient;

    public StudentClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("http://localhost:8082")
                .build();
    }

    public List<Student> getStudentsByLevel(String level) {
        return webClient.get()
                .uri("/students/level/{level}", level)
                .retrieve()
                .bodyToFlux(Student.class)
                .collectList()
                .block();
    }
}