package org.ms.mymcpserver;

import org.ms.mymcpserver.services.CourseService;
import org.ms.mymcpserver.services.RecommendationService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class MyMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyMcpServerApplication.class, args);
	}
	@Bean
	public List<ToolCallback> toolCallbacks(
			CourseService courseService,
			RecommendationService recommendationService
	) {
		List<ToolCallback> list = new ArrayList<>();

		// Déplier les tableaux renvoyés par ToolCallbacks.from()
		list.addAll(Arrays.asList(ToolCallbacks.from(courseService)));
		list.addAll(Arrays.asList(ToolCallbacks.from(recommendationService)));

		return list;
	}


}
