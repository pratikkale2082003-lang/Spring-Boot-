package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.UserRepository.employee_Repository;
import com.example.demo.model.employee;

@Service
public class emplyeeservice {

	@Autowired
	 employee_Repository ro;
	
	@PostMapping("/employer")
	 public void saveemployee(employee e) {
		 
		ro.save(e);
	 }
	
	 public List<employee> show(){
		 
		  return ro.findAll();
		  
	 }
	 public void deleteemployyr(int id) {
		 ro.deleteById(id);
	 }
}
