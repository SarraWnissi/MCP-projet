package org.ms.mcpprofservice.model;

import java.util.List;

public record Professor(
        String id,
        String name,
        String email,
        String specialty,
        List<String> taughtCourseTitles,
        int experienceYears
) {}
