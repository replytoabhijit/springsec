package com.springsec.abhispringsec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AbhispringsecApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext appContext =  SpringApplication.run(AbhispringsecApplication.class, args);
		System.out.println("Context Creeated");
	}

}
