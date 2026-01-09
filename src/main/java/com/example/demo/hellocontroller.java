package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class hellocontroller {

	 @Autowired
	    private helloservice service;

	    @GetMapping("/user")
	    public User getUser() {
	        return service.getUser();
	    }
}
