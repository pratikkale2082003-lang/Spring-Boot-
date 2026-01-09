package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.UserRepository.UserRepository1;
import com.example.demo.model.Usernamemodel;

@Controller
public class studentregistercontroller {

    @Autowired
    UserRepository1 repo;
    
    @GetMapping("/registration")
    public String djd() {
        return "registration";
    }

    @PostMapping("/registration")
    public String register(Usernamemodel m) {
        repo.save(m);
        System.out.println("Registration Successfully");
        return "redirect:/success";   // IMPORTANT → redirect
    }

    // Show All Records
    @GetMapping("/success")
    public String wel(Model m) {
        m.addAttribute("register", repo.findAll());
        return "success";
    }

    // Delete Record
    @GetMapping("/delete7/{id}")
    public String deletestudent(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/success";   // Reload the table
    }
}
