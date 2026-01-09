package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.UserRepository.studentrepository;
import com.example.demo.model.student;



@Service
public class studentservice {

	@Autowired
	studentrepository repo;
	
	  @PostMapping("/saveform")
	  public void registe(student m) {
		 
	repo.save(m);
	  }
	  
//	   list
	 public List<student> show() {
		 return repo.findAll(); // select * from all record insert 
	 }
	 
	  public void delete(int id) {
		  repo.deleteById(id); // delete record
	  
}
	  public student getById(int id) {
	        return repo.findById(id).orElse(null);  // profile Edit
	    }

	  
	  
	  public student login(String email, String password) {
	        return repo.findByEmailAndPassword(email, password);  // login form
	    }
	  
	  public List<student> searchStudent(String keyword) {
	        return repo.findByFullnameContainingIgnoreCase(keyword);  // search
	    
	}
}