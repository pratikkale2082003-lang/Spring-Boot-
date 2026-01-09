package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.UserRepository.ipl_Repository;
import com.example.demo.model.iplmodel;

@Service
public class ipl_service {

	
	@Autowired
	ipl_Repository rao;
	
	  @PostMapping("/india1")
	  public void savedata(iplmodel m) {
		 
	rao.save(m);
	  }
	
	  
	  public void deleteid(int id) {
		  rao.deleteById(id);
	  }
	  
	public   List<iplmodel> getplayer() {
		return rao.findAll();
	}
}
