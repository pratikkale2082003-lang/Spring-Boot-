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

import com.example.demo.model.student;
import com.example.demo.service.studentservice;

import jakarta.servlet.http.HttpSession;

@Controller
public class StudentdataController {

    @Autowired
    studentservice sr;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/register1")
    public String registerPage() {
        return "register1";
    }

    @GetMapping("/login1")
    public String loginPage() {
        return "login1";
    }
    
//    login page
    @PostMapping("/login1")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model m,
                        HttpSession session) {

        student s1 = sr.login(email, password);

        if (s1 != null) {
            session.setAttribute("user", s1); // save user in session
            System.out.println("Login successful");
            return "redirect:/dash";
        } else {
            m.addAttribute("error", "Invalid Email or Password!");
            System.out.println("Login failed");
            return "login1";
        }
    }

    @GetMapping("/dash")
    public String dashboard(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login1";  
        }

        return "dash";  
    }


    @GetMapping("/logout1")
    public String logout(HttpSession session) {
        session.invalidate();
        return "logout1";
    }

    //insert data in database
    @PostMapping("/saveform")
    public String register(@ModelAttribute student s) {
        sr.registe(s);
        System.out.println("Insert successfully");
        return "redirect:/viewdata";
    }

    // show data in pages
    @GetMapping("/viewdata")
    public String view(Model m) {
        List<student> d = sr.show();
        m.addAttribute("student", d);
        return "viewdata";
    }

    
    // delete
    @GetMapping("/delete9/{id}")
    public String delete(@PathVariable int id) {
        sr.delete(id);
        return "redirect:/viewdata";
    }
    
    
    // profile edit
    @GetMapping("/profile_edit")
    
    public String edit(@RequestParam int id, Model m) {
    	  student s =sr.getById(id);
    	  m.addAttribute("stu", s);
    	  
    	return  "profile_edit";
    }
    
    @PostMapping("/profile_edit")
    public String editw(@ModelAttribute student s) {
    	
    	sr.registe(s);
    	 return "redirect:/viewdata";
    }
    
    
    
    //delete multiple
    @PostMapping("/delete-multiple")
    public String deleteMultiple(@RequestParam("selectedIds") List<Integer> ids) {

        for(Integer id : ids){
           sr.delete(id);
        }
        return "redirect:/viewdata";
    }


    // search
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {

        List<student> result = sr.searchStudent(keyword);

        model.addAttribute("student", result);
        model.addAttribute("keyword", keyword);

        return "viewdata";
    }
}

