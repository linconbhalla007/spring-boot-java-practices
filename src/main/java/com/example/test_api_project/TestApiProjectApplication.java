package com.example.test_api_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class TestApiProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestApiProjectApplication.class, args);
	}
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**") // Specify the endpoint you want to allow CORS for
						.allowedOrigins("http://localhost:3000"); // Allow requests from this origin
//						.allowedMethods("GET", "POST", "PUT", "DELETE") // Allowed HTTP methods
//						.allowCredentials(true); // Allow sending cookies, if any
			}
		};
	}
}
