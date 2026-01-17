package org.ms.mymcpserver.services;

import org.ms.mymcpserver.client.CourseClient;
import org.ms.mymcpserver.client.ProfClient;
import org.ms.mymcpserver.client.StudentClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RecommendationService {

    private final StudentClient studentClient;
    private final CourseClient courseClient;
    private final ProfClient profClient;

    public RecommendationService(
            StudentClient studentClient,
            CourseClient courseClient,
            ProfClient profClient
    ) {
        this.studentClient = studentClient;
        this.courseClient = courseClient;
        this.profClient = profClient;
    }

    @Tool(
            name = "recommend_professor_for_students",
            description = "Recommend professors and courses for students"
    )
    public Map<String, Object> recommend(String level, String field) {

        var students = studentClient.getStudentsByLevel(level);
        var courses = courseClient.getCoursesByCategory(field);
        var professors = profClient.getProfessorsBySpecialty(field);

        return Map.of(
                "students", students,
                "courses", courses,
                "professors", professors
        );
    }
}