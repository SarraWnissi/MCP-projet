package org.ms.mcpstudentservice.model;

import java.util.List;

public record Student(
        String id,
        String name,
        String email,
        String level,
        String field,
        List<String> enrolledCourseIds
) {}

