package org.ms.mcpstudentservice.services;

import jakarta.annotation.PostConstruct;
import org.ms.mcpstudentservice.model.Student;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    @PostConstruct
    public void init() {

        students.add(new Student(
                UUID.randomUUID().toString(),
                "Ali",
                "ali@example.com",
                "L1",
                "Computer Science",
                Arrays.asList("COURSE_FLUTTER", "COURSE_DOCKER")
        ));

        students.add(new Student(
                UUID.randomUUID().toString(),
                "Sarra",
                "sarra@example.com",
                "L2",
                "big data",
                Arrays.asList("COURSE_AI")
        ));

        students.add(new Student(
                UUID.randomUUID().toString(),
                "Yassine",
                "ya@gmail.com",
                "L1",
                "big data",
                Arrays.asList("COURSE_FLUTTER")
        ));
    }


    @Tool(
            name = "get_all_students",
            description = "Get all students"
    )
    public List<Student> getAllStudents() {
        return students;
    }

    @Tool(
            name = "get_students_by_level",
            description = "Get all students by academic level"
    )
    public List<Student> getByLevel(String level) {
        if (level == null) return List.of();

        return students.stream()
                .filter(s -> s.level().equalsIgnoreCase(level))
                .toList();
    }

    @Tool(
            name = "get_students_by_course",
            description = "Get students enrolled in a given course ID"
    )
    public List<Student> getByCourse(String courseId) {
        if (courseId == null) return List.of();

        return students.stream()
                .filter(s -> s.enrolledCourseIds().contains(courseId))
                .toList();
    }
}
