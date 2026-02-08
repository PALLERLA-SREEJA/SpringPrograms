package com.example.demo;
import org.springframework.stereotype.*;

@Service
public class SessionService {
	public SessionService() {
		System.out.println("ghftyfy");
	}
	public String getMessage() {
		return "Session Service called";
					}

}
