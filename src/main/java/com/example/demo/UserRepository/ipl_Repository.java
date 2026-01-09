package com.example.demo.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.iplmodel;

public interface ipl_Repository  extends JpaRepository<iplmodel, Integer> {

	
}
