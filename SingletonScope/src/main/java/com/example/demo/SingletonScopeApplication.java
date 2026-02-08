package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SingletonScopeApplication {

	public static void main(String[] args) {
	ApplicationContext context=	SpringApplication.run(SingletonScopeApplication.class, args);
	MessageService obj1=context.getBean(MessageService.class);
	MessageService obj2=context.getBean(MessageService.class);
	System.out.println(obj1.getMessage());
	System.out.println("obj1 hasCode:"+obj1.hashCode());
	System.out.println("obj2 hasCode:"+obj2.hashCode());
	if(obj1==obj2) {
		System.out.println("same object");
	}
	else {
		System.out.println("different object");
	}
	}

}
