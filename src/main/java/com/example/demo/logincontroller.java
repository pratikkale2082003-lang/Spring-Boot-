package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class logincontroller {
	@GetMapping("/login")
	public String ShowLogin() {
		
		 System.out.println("Sucessfully");
		 return "login";
		 
	}
	

	@PostMapping("/login")
	public String login(@RequestParam String email, @RequestParam String password, Model m ) {
		
		if(email.equals("pratikkale2082003@gmail.com")&& password.equals("7733")) {
			m.addAttribute("email",email);
			return "dashboard";
		}
		else {
			m.addAttribute("msg", "Invalid Email Or PassWord");
			
		 return "login";
		}
		
		
	}
	@GetMapping("/dashboard")
		public String dashbo(HttpSession s, Model m) {
			
		
		String email = (String) s.getAttribute("email");
		 if (email == null) {
			 return "redirect:/login";
			 
		 } 
		 m.addAttribute("email",email);
		 return "dashboard";
		}
	
	@GetMapping("/logout")
	public String logout(HttpSession s) {
		s.invalidate();
		return "logout";
		
		
	}
	
	@PostMapping("/logout")
	public String logoutq(HttpSession s)
	{
		s.invalidate();
		return "logout";
	}
	}


