package com.pensiones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class Cerom2Application {

	public static void main(String[] args) {
		SpringApplication.run(Cerom2Application.class, args);
	}

}
