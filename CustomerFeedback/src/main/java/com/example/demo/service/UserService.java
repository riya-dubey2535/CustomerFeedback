package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepository;
	
	public boolean register(String username, String password,String email) {
		if(userRepository.existsByUsername(username)) return false;
		if(userRepository.existsByEmail(email)) return false;
		User user=new User(username,password,email);
		userRepository.save(user);
		return true;
		
	}
	
	public User login(String username, String password) {
		User user=userRepository.findByUsername(username);
		if(user!=null && user.getPassword().equals(password)) return user;
		return null;
	}
	
	public List<User> getAllUser(){
		return userRepository.findAll();
	}
	
	public User findById(Integer id) {
		return userRepository.findById(id).orElse(null);
	}
	
	public void deleteUser(Integer id) {
		userRepository.deleteById(id);
	}
}
