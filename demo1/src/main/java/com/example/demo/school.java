package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
public class school {

	public static void main(String[] args) {
		ApplicationContext context=
		SpringApplication.run(school.class, args);
		BeanApplication school =context.getBean(BeanApplication.class);
		BeanApplication.start();
	}

}
