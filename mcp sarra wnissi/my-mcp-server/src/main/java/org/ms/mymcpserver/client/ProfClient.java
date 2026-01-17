package org.ms.mymcpserver.client;

import org.ms.mymcpserver.model.Professor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ProfClient {

    private final WebClient webClient;

    public ProfClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("http://localhost:8083")
                .build();
    }

    public List<Professor> getProfessorsBySpecialty(String specialty) {
        return webClient.get()
                .uri("/professors/specialty/{specialty}", specialty)
                .retrieve()
                .bodyToFlux(Professor.class)
                .collectList()
                .block();
    }
}
