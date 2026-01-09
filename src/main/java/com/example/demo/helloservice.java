package com.example.demo;

import org.springframework.stereotype.Service;



@Service
public class helloservice {

	
	   public User getUser() {
	        return new User("Pratik", 25);
	    }
	   
	   
}
