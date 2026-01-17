package org.ms.mcpstudentservice;

import org.ms.mcpstudentservice.services.StudentService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpStudentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpStudentServiceApplication.class, args);
    }


    @Bean
    List<ToolCallback> tools(StudentService studentService) {
        return List.of(ToolCallbacks.from(studentService));
    }
}
