package com.example.reddit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RedditCloneApplication {


	@Bean
	public CommandLineRunner printDbUrl(
			@Value("${spring.datasource.url:NOT_SET}") String url) {
		return args -> System.out.println(">>> DB URL = " + url);
	}
	public static void main(String[] args) {
		SpringApplication.run(RedditCloneApplication.class, args);
	}

}
