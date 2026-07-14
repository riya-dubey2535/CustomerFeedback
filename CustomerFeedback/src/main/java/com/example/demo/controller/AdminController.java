package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;
import com.example.demo.service.*;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private FeedbackService feedbackService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        List<Feedback> allFeedbacks = feedbackService.getAllFeedback();
        model.addAttribute("feedbacks", allFeedbacks);
        
        List<User> allUsers = userService.getAllUser();
        model.addAttribute("users", allUsers);
        
        return "admin-dashboard";
    }
    
    @PostMapping("/feedback/update/{id}")
    public String updateFeedback(@PathVariable Integer id, @RequestParam String content) {
        feedbackService.updateFeedback(id, content);
        return "redirect:/admin/dashboard?updated";
    }
    
    @PostMapping("/feedback/delete/{id}")
    public String deleteFeedback(@PathVariable Integer id) {
        feedbackService.deleteFeedback(id);
        return "redirect:/admin/dashboard?deleted";
    }
    
    @PostMapping("/user/delete/{id}")
    public String deleteUser(@PathVariable Integer id, HttpSession session) {
        User currentUser = (User) session.getAttribute("user");
        if (currentUser.getId() == id) {
            return "redirect:/admin/dashboard?error=Cannot delete yourself";
        }
        userService.deleteUser(id);
        return "redirect:/admin/dashboard?userDeleted";
    }
}