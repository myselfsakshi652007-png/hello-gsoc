package com.example.hello_gsoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HelloGsocApplication {

	public record Greeting(String student, String track, String message) {}

	public static void main(String[] args) {
		SpringApplication.run(HelloGsocApplication.class, args);
	}

	@GetMapping("/hello")
	public Greeting hello(@RequestParam(value = "name", defaultValue = "Sakshi") String name) {
		return new Greeting(name, "Backend Java", "Ready for GSoC!");
	}
}
