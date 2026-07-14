package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;
import com.example.demo.service.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class FeedbackController {
    
    @Autowired
    private FeedbackService feedbackService;
    
    @GetMapping("/feedback")
    public String showFeedback(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Feedback> feedbacks = feedbackService.getUserFeedback(user);
        
        
        if (!feedbacks.isEmpty()) {
            model.addAttribute("existingFeedback", feedbacks.get(0));
            model.addAttribute("hasFeedback", true);
        } else {
            model.addAttribute("hasFeedback", false);
        }
        
        
        model.addAttribute("showAddForm", false);
        model.addAttribute("showEditForm", false);
        
        return "feedback";
    }
    
    @GetMapping("/feedback/add")
    public String addFeedback(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Feedback> feedbacks = feedbackService.getUserFeedback(user);
        
        if (!feedbacks.isEmpty()) {
            model.addAttribute("existingFeedback", feedbacks.get(0));
            model.addAttribute("hasFeedback", true);
        } else {
            model.addAttribute("hasFeedback", false);
        }
        
        model.addAttribute("showAddForm", true);
        model.addAttribute("showEditForm", false);
        
        return "feedback";
    }
    
    @GetMapping("/feedback/edit")
    public String editFeedback(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Feedback> feedbacks = feedbackService.getUserFeedback(user);
        
        if (!feedbacks.isEmpty()) {
            model.addAttribute("existingFeedback", feedbacks.get(0));
            model.addAttribute("hasFeedback", true);
        } else {
            model.addAttribute("hasFeedback", false);
        }
        
        model.addAttribute("showAddForm", false);
        model.addAttribute("showEditForm", true);
        
        return "feedback";
    }
    
    @PostMapping("/feedback/save")
    public String saveFeedback(@RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Feedback> existing = feedbackService.getUserFeedback(user);
        
        if (!existing.isEmpty()) {
            feedbackService.updateFeedback(existing.get(0).getId(), content);
            return "redirect:/feedback?updated";
        } else {
            feedbackService.saveFeedback(content, user);
            return "redirect:/feedback?saved";
        }
    }
    
    @PostMapping("/feedback/update")
    public String updateFeedback(@RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        
        List<Feedback> existing = feedbackService.getUserFeedback(user);
        
        if (!existing.isEmpty()) {
            feedbackService.updateFeedback(existing.get(0).getId(), content);
        }
        
        return "redirect:/feedback?updated";
    }
}