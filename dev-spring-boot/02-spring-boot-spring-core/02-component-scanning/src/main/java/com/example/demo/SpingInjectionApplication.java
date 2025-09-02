package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
		scanBasePackages = {"com.example.demo",
		"com.luv2code.util"}
)
public class SpingInjectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpingInjectionApplication.class, args);
	}

}
