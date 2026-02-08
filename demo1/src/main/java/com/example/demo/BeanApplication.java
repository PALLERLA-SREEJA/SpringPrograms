package com.example.demo;



	

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Component;

	@Component
	public class BeanApplication {	//Spring injects the Student bean

	    @Autowired
	    private Student student;

	    public static void start() {
	        student.study();
	    }
	}