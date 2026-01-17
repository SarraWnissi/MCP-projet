package org.ms.mcpprofservice.services;
import jakarta.annotation.PostConstruct;
import org.ms.mcpprofservice.model.Professor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProfessorService {

    private final List<Professor> professors = new ArrayList<>();

    @PostConstruct
    public void init() {

        professors.add(new Professor(
                UUID.randomUUID().toString(),
                "Mohamed Youssfi",
                "youssfi@example.com",
                "AI / Big Data",
                List.of("Artificial Intelligence"),
                15
        ));

        professors.add(new Professor(
                UUID.randomUUID().toString(),
                "Amine Ben Salah",
                "amine@example.com",
                "DevOps",
                List.of("Docker"),
                10
        ));

        professors.add(new Professor(
                UUID.randomUUID().toString(),
                "Sonia Trabelsi",
                "sonia@example.com",
                "Mobile Development",
                List.of("Flutter"),
                8
        ));
    }

    // 🔹 MCP TOOL
    @Tool(
            name = "get_all_professors",
            description = "Get all professors"
    )
    public List<Professor> getAll() {
        return professors;
    }

    // 🔹 MCP TOOL
    @Tool(
            name = "get_professor_by_specialty",
            description = "Get professors by specialty"
    )
    public List<Professor> bySpecialty(String specialty) {
        if (specialty == null) return List.of();

        return professors.stream()
                .filter(p -> p.specialty().toLowerCase().contains(specialty.toLowerCase()))
                .toList();
    }

    // 🔹 MCP TOOL
    @Tool(
            name = "get_professor_by_course",
            description = "Get professors teaching a given course"
    )
    public List<Professor> byCourse(String courseTitle) {
        if (courseTitle == null) return List.of();

        return professors.stream()
                .filter(p -> p.taughtCourseTitles().contains(courseTitle))
                .toList();
    }

    // 🔹 MCP TOOL
    @Tool(
            name = "get_senior_professors",
            description = "Get professors with more than N years of experience"
    )
    public List<Professor> seniors(int minYears) {
        return professors.stream()
                .filter(p -> p.experienceYears() >= minYears)
                .toList();
    }
}