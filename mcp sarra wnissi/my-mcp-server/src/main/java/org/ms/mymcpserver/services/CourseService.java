package org.ms.mymcpserver.services;

import jakarta.annotation.PostConstruct;
import org.ms.mymcpserver.model.Course;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    @PostConstruct
    public void init() {

        courses.add(new Course(
                UUID.randomUUID().toString(),
                "Flutter",
                "Mobile",
                "Beginner",
                "English",
                12,
                "Professor Mohamed Youssfi",
                "YouTube",
                "https://www.youtube.com/watch?v=DvAq5dKN5uk&list=PLzFUEeWdXH-0xB7f8dxMCcwZKIdLaLMRL"
        ));

        courses.add(new Course(
                UUID.randomUUID().toString(),
                "Artificial Intelligence",
                "AI",
                "Intermediate",
                "English",
                20,
                "Professor Mohamed Youssfi",
                "YouTube",
                "https://www.youtube.com/watch?v=aV8tqlTp0AE&list=PLbVeJQ3E0gl2HZnKZGMDjwqS67Dqb2KVv"
        ));

        courses.add(new Course(
                UUID.randomUUID().toString(),
                "Docker",
                "DevOps",
                "Beginner",
                "English",
                8,
                "Professor Mohamed Youssfi",
                "YouTube",
                "https://www.youtube.com/watch?v=CPS5yXzLBwQ&list=PLxr551TUsmApVwBMzhtLqrWqcKQs4sh19"
        ));
    }

    // 🔹 MCP TOOL : tous les cours
    @Tool(
            name = "get_all_courses",
            description = "Get all available courses"
    )
    public List<Course> getAllCourses() {
        return courses;
    }

    // 🔹 MCP TOOL : par titre
    @Tool(
            name = "get_course_by_title",
            description = "Get a course by its title"
    )
    public Course getByTitle(String title) {
        return courses.stream()
                .filter(c -> c.title().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    // 🔹 MCP TOOL : par catégorie
    @Tool(
            name = "get_courses_by_category",
            description = "Get courses by category"
    )
    public List<Course> getByCategory(String category) {
        if (category == null) return List.of();

        return courses.stream()
                .filter(c -> c.category().equalsIgnoreCase(category))
                .toList();
    }

    // 🔹 MCP TOOL : par niveau
    @Tool(
            name = "get_courses_by_level",
            description = "Get courses by difficulty level"
    )
    public List<Course> getByLevel(String level) {
        if (level == null) return List.of();

        return courses.stream()
                .filter(c -> c.level().equalsIgnoreCase(level))
                .toList();
    }

    // 🔹 MCP TOOL : recherche globale
    @Tool(
            name = "search_courses",
            description = "Search courses by keyword"
    )
    public List<Course> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return List.of();

        return courses.stream()
                .filter(c ->
                        c.title().toLowerCase().contains(keyword.toLowerCase()) ||
                                c.category().toLowerCase().contains(keyword.toLowerCase()) ||
                                c.language().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }
    @Tool(
            name = "get_course_statistics",
            description = "Get statistics about courses (count by category and level)"
    )
    public Map<String, Long> statsByCategory() {
        return courses.stream()
                .collect(Collectors.groupingBy(
                        Course::category,
                        Collectors.counting()
                ));
    }

}
