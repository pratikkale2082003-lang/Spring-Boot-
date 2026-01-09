package com.example.demo.UserRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.student;

public interface studentrepository extends JpaRepository<student, Integer> {

	

	student findByEmailAndPassword(String email, String password);

	List<student> findByFullnameContainingIgnoreCase(String keyword);

}
