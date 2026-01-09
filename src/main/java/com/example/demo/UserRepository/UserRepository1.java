package com.example.demo.UserRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Usernamemodel;

public interface UserRepository1 extends JpaRepository<Usernamemodel, Integer> {

}
