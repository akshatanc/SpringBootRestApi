package com.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.spring.dao.User;
import com.spring.service.UserService;

import jakarta.validation.Valid;

@Controller
public class UserController {
	
	@Autowired
	public UserService userService;
	
	@GetMapping("/")
	public String loadForm(Model model) {
		
		model.addAttribute("user", new User());
		
		return "index";
	}
	
	
	@PostMapping("/user")
	public String handleSubmit(@Valid @ModelAttribute("user") User user, BindingResult result, Model model) {
		
		
		if(result.hasErrors()) {
			return "index";
		}
		
		boolean isSaved = userService.saveUser(user);
		if(isSaved) {
			model.addAttribute("smsg", "User Saved...");
		} else {
			model.addAttribute("emsg", "User Not Saved...");
		}
		
		return "index";
		
	}
	
	
	@GetMapping("/users")
	public String getUsers(Model model){
		
		List<User> allUsers = userService.getAllUsers();
		model.addAttribute("users", allUsers);
		
		System.out.println(allUsers.get(0).getUid());
		
		return "users";
		
	}
	
	@GetMapping("/addUser")
	public String addUser(Model model){
		
		return "redirect:/";
		
	}
	
	
	@PutMapping("/editUser/{id}")
	public String editUser(@PathVariable Integer id, Model model) {
		
		User user = userService.getUserForUpdate(id);
		
		model.addAttribute("user", user);
		
		return "index";
	}

}
