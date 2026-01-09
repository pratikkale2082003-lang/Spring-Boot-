package com.example.demo.controller;


import com.example.demo.model.iplmodel;
import com.example.demo.service.ipl_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class ipl1_controller {
	
	@Autowired
	ipl_service service;
	
	@GetMapping("/india1")
	 public String sfs() {
		 
		 return  "iplauction";
	 }
	
	
	 @PostMapping("/india1")
	    public String savePlayer(@ModelAttribute iplmodel m) {
		  service.savedata(m);
		   System.out.println("sucessfully save");
	        return "redirect:ipl1";
	    }
	 
 @GetMapping("/ipl1")
 public String wel(Model m) {
	 
	 List<iplmodel>  list = service.getplayer();
	 m.addAttribute("india", list);
	return "ipl1";
	
 }
 
 
 @GetMapping("/delete8/{id}")
  public String dedg(@PathVariable int id) {
	  
	  service.deleteid(id);
	return "redirect:/ipl1";
	  
  }
 
}