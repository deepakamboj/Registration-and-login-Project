package com.example.registration_login.service;

import java.util.List;

import com.example.registration_login.dto.UserDto;
import com.example.registration_login.entity.User;

public interface UserService {

	void saveUser(UserDto userDto);

	User findUserByEmail(String email);
	List<UserDto> findAllUsers();
}
