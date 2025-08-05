package com.spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.dao.User;
import com.spring.repository.UserRepo;

@Service
public class UserService {
	
	private UserRepo userRepo;

	public UserService(UserRepo userRepo) {
		this.userRepo = userRepo;
	}
		
	public boolean saveUser(User user) {
		
		User userData = new User();
		
		userData.setName(user.getName());
		userData.setEmail(user.getEmail());
		userData.setPhno(user.getPhno());

		userRepo.save(userData);

		return true;
		
	}
	
	public List<User> getAllUsers(){
		List<User> allUsers = userRepo.findAll();
		
		return allUsers;
	}
	
	public User getUserForUpdate(Integer id) {
		User user = userRepo.findById(id).orElse(null);
		return user;
	}

}
