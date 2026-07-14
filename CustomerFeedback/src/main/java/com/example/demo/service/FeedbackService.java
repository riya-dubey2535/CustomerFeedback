package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;
import com.example.demo.repository.FeedbackRepo;

@Service
public class FeedbackService {
	
	@Autowired
	private FeedbackRepo feedbackRepository;
	
	public void saveFeedback(String content,User user) {
		Feedback feedback=new Feedback(content,user);
		feedbackRepository.save(feedback);
	}
	
	public void updateFeedback(Integer feedbackId,String newContent) {
		Feedback feedback=feedbackRepository.findById(feedbackId).orElse(null);
		if(feedback != null) {
			feedback.setContent(newContent);
			feedbackRepository.save(feedback);
		}
	}
	
	public List<Feedback> getUserFeedback(User user){
		return feedbackRepository.findByUser(user);
	}
	
	public List<Feedback> getAllFeedback(){
		return feedbackRepository.findAllByOrderByCreatedAtDesc();
	}
	
	public void deleteFeedback(Integer id) {
		feedbackRepository.deleteById(id);
	}
}
