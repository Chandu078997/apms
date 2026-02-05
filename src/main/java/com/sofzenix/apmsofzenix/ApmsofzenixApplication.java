package com.sofzenix.apmsofzenix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ApmsofzenixApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApmsofzenixApplication.class, args);
	}

}
