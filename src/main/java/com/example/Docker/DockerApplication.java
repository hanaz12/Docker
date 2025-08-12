package com.example.Docker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DockerApplication {

	public static void main(String[] args) {

		SpringApplication.run(DockerApplication.class, args);
	}
@Bean
	public CommandLineRunner run(DemoRepository demoRepository) {
		return args -> {
			demoRepository.save(new DemoEntity("Docker","Docker description"));
		};
}
}
