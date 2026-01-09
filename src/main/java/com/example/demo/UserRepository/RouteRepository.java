package com.example.demo.UserRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.route;

public interface RouteRepository extends JpaRepository<route, Integer> {

	
	 List<route> findBySourceAndDestination(String source, String destination);
	 
}
