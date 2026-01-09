package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.example.demo.model.bankaccount7;
import com.example.demo.service.bankaccount_service;

@Controller
public class bankaccount_controller {
	
	
@Autowired 
bankaccount_service  sr;
	 
	@GetMapping("/account")
	 public String sfs() {
		 
		 return  "account";
	 }
	
	
	 @PostMapping("/account")
	  public  String account(@ModelAttribute bankaccount7 bank) {
		 
		 sr.savebankaccount(bank);
		 System.out.println("insert the data Sucessfully");
		 
		 return "redirect:/bankaccount";   //
	 }
	 
	 
	 @GetMapping("/bankaccount")
	 public String view(Model m) {
		 List<bankaccount7> bank = sr.getAll();
		 
		 m.addAttribute("data", bank);
		return "bankaccount";
		 
	 }
	 
	 @PostMapping("/deposit")
	 
	 public String  depositwe(@RequestParam int id,@RequestParam double amount ) {
		 
		 sr.deposit(id, amount);
		 return "redirect:/bankaccount";
	 }
	 
	 
	 @PostMapping("/withdraw")
	    public String withdraw(@RequestParam int id, @RequestParam double amount) {
	      sr.withdraw(id, amount);
	      return "redirect:/bankaccount";
	    }
	 
	  @GetMapping("/delete6{id}")
	  public String deleteAccount(@PathVariable  int id) {
		   sr.deleteid(id);
		   return "redirect:/bankaccount";
	  }
}
