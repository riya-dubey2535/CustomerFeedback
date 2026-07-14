package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String home() {
		return "redirect:/login";
	}
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String username,@RequestParam String password,HttpSession session,Model model) {
		User user=userService.login(username, password);
		if(user != null) {
			session.setAttribute("user", user);
			if("ADMIN".equals(user.getRole())) return "redirect:/admin/dashboard";
			else return "redirect:/feedback";
		}
		else {
			model.addAttribute("error", "Invalid Credentials");
			return "login";
		}
	}
	
	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}
	
	@PostMapping("/register")
	public String register(@RequestParam String username, @RequestParam String password, @RequestParam String email, Model model) {
		if(userService.register(username, password, email))
			return "redirect:/login?registered";
		else {
			model.addAttribute("error", "Username or email already exists");
			return "register";
		}
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
