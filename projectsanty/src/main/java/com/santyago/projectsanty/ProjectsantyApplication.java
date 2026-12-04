package com.santyago.projectsanty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ProjectsantyApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectsantyApplication.class, args);
		System.out.println("       +--^----------,--------,-----,--------^-,");
		System.out.println("       | |||||||||   `--------'     |          O   💥 💨 ═══▶");
		System.out.println("       `+---------------------------^----------|");
		System.out.println("         `\\_,---------,---------,--------------'");
		System.out.println("           / XXXXXX /'|       /'");
		System.out.println("          / XXXXXX /  `\\    /'");
		System.out.println("         / XXXXXX /`-------'");
		System.out.println("        / XXXXXX /");
		System.out.println("       / XXXXXX /");
		System.out.println("      (________( ");
		System.out.println("       `------'");
		System.out.println();

	}
	@Configuration
	public static class MyConfiguration{
		@Bean
		public WebMvcConfigurer corsConfigurer(){
			return new WebMvcConfigurer() {
				@Override
				public void addCorsMappings(CorsRegistry registry) {
					registry.addMapping("/**")
							.allowedHeaders("HEAD","GET","POST","DELETE","PATCH");

				}
			};
		}
	}


}
