package com.ocularai.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Using "excludeName" as text strings so we don't even need to import them!
@SpringBootApplication(excludeName = {
		"org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration",
		"org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration"
})
public class OcularAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(OcularAiApplication.class, args);
	}

}