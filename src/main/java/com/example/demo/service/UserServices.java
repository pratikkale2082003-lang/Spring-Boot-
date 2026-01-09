package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.UserRepository.UserModelRepository;
import com.example.demo.model.UserModel;

@Service
public class UserServices {

    @Autowired
    private UserModelRepository userRepo;

    public UserModel login(String username, String password) {
        return userRepo.findByUsername(username).filter(u -> u.getPassword().equals(password)).orElse(null);
    }

    public UserModel register(UserModel user) {
        return userRepo.save(user);
    }
    public UserModel getUserById(Integer id) {
        return userRepo.findById(id).orElse(null);
    }

    public List<UserModel> getStaffUsers() {
        return userRepo.findByRole(UserModel.Role.staff); // Only staff
    }
    
}
