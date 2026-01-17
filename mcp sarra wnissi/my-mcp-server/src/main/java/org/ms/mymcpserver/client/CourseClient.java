package org.ms.mymcpserver.client;

import org.ms.mymcpserver.model.Course;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class CourseClient {

    private final WebClient webClient;

    public CourseClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public List<Course> getCoursesByCategory(String category) {
        return webClient.get()
                .uri("/courses/category/{category}", category)
                .retrieve()
                .bodyToFlux(Course.class)
                .collectList()
                .block();
    }
}