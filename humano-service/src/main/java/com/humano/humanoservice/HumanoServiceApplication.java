package com.humano.humanoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class HumanoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HumanoServiceApplication.class, args);
	}

}
