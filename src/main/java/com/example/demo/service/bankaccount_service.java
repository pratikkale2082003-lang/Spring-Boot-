package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.UserRepository.bankaccount_Repository;
import com.example.demo.model.bankaccount7;

@Service
public class bankaccount_service {

	
	@Autowired
	private bankaccount_Repository repo;
	
	 @PostMapping("/account")
	public void savebankaccount(bankaccount7 b) {
		 repo.save(b);
		 
	 }
	public List<bankaccount7> getAll(){
		return repo.findAll();
	}
	 
	 
	 public  void deposit(int id, double amount ) {
		 bankaccount7 ac = repo.findById(id).orElse(null);
		 
		 if(ac != null) {
			 ac.setIntial_balance(ac.getIntial_balance()+ amount);
			 repo.save(ac);
		 }
	 }
	 
	 public void withdraw(int id, double amount) {
	        bankaccount7 ac = repo.findById(id).orElse(null);
	       if( ac != null && ac.getIntial_balance() >= amount) {
	    	   ac.setIntial_balance(ac.getIntial_balance()-amount);
	            repo.save(ac);
	        }
	    }

	 
	 
	  public void deleteid(int id)
	  {
		  repo.deleteById(id);
	  }
}
