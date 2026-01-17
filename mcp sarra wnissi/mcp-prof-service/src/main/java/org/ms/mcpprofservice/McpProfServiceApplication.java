package org.ms.mcpprofservice;

import org.ms.mcpprofservice.services.ProfessorService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpProfServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpProfServiceApplication.class, args);
	}

	@Bean
	public List<ToolCallback> toolCallbacks(ProfessorService professorService) {
		return List.of(
				ToolCallbacks.from(professorService)
		);
	}
}
