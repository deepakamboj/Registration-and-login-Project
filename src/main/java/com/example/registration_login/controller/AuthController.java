package com.example.registration_login.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.registration_login.dto.UserDto;
import com.example.registration_login.entity.User;
import com.example.registration_login.service.UserService;

import jakarta.validation.Valid;

@Controller
public class AuthController {
	
	private UserService userService;
	
	
	public AuthController(UserService userService) {
		super();
		this.userService = userService;
	}

	//Handler method to handle home page request
	@GetMapping("/index")
	public String home() {
		return "index";
	}
	
	// Handler method to handle login request
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	//Handler method to handle user registration form request
	@GetMapping("/register")
	public String showRegistrationForm(Model model) {//Model is to store the model data
		//create model object to store form data
		UserDto user = new UserDto();
		model.addAttribute("user",user);//adding the userDto object into model
		return "register";//returning the view
		
	}
	//handler method to handle user registration form submit request
	@PostMapping("/register/save")
	public String registration(@Valid @ModelAttribute("user") UserDto userDto,
			                     BindingResult result,Model model) {
		User existingUser = userService.findUserByEmail(userDto.getEmail());
		if(existingUser!=null && existingUser.getEmail()!=null && !existingUser.getEmail().isEmpty()) {
			result.rejectValue("email", null, "This email is already exists");
		}
		if(result.hasErrors()) {
			model.addAttribute("user",userDto);
			return "register";
		}
		
		userService.saveUser(userDto);
		return "redirect:/register?success";
	}
	@GetMapping("/users")
	public String users(Model model) {
		List<UserDto> users = userService.findAllUsers();
		model.addAttribute("users", users);
		return "users";
	}
	

}
