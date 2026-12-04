package com.k4.proyecto_springboot_k4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
public class ProyectoSpringbootK4Application {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoSpringbootK4Application.class, args);
		System.out.println("Here");
	}

	@Configuration
	public static class MyConfiguration(){
		@Bean
		public WebMvcConfigurer(){
			return new WebMvcConfigurer() {
				@Override
				public void addCorsMappings(CorsRegistry registry) {
					registry.addMapping(pathPattern:/**)
					 		.allowedHeaders("HEAD", "GET", "POST", "DELETE", "PATCH");
				}
			};
		}
	}
}
