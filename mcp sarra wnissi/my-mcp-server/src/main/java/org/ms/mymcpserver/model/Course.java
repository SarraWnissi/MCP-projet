package org.ms.mymcpserver.model;
public record Course(
        String id,
        String title,
        String category,
        String level,
        String language,
        int durationHours,
        String teacherName,
        String platform,
        String url
) {}

