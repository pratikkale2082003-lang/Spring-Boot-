package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.employee;
import com.example.demo.service.emplyeeservice;

@Controller
public class employee_controller {

	@Autowired
	 emplyeeservice er;
	
	
	@GetMapping("/employer")
	public String sfd() {
		
		 return "company";
	}
	
	
	@PostMapping("/employer")
	public String Showemployee(@ModelAttribute employee e ) {
		er.saveemployee(e);
		 System.out.println("Insert data Sucessfully");
		  return "redirect:showdetail";
	}
	
	 @GetMapping("/showdetail")
	public String show(Model m) {
		
		 List<employee>  emp = er.show();
		 m.addAttribute("employee", emp);
		 return "showdetail";
		 
	 }
	 
	 @GetMapping("/delete4{id}")
	 public String dede(@PathVariable int id ) {
		 er.deleteemployyr(id);
		 
		return "redirect:/showdetail";
		 
	 }
	 
}
