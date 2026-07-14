package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Feedback;
import com.example.demo.entity.User;

public interface FeedbackRepo extends JpaRepository<Feedback, Integer>{
	List<Feedback> findByUser(User user);
    List<Feedback> findAllByOrderByCreatedAtDesc();
}