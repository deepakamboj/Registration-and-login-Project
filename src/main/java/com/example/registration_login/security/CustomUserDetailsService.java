package com.example.registration_login.security;

import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.registration_login.entity.User;
import com.example.registration_login.repository.UserRepository;

@Service
//Override the method of UserDetailsService interface
	//this class is used to load the user from the database means the existing/registered user can access DB
public class CustomUserDetailsService implements UserDetailsService{
	private UserRepository userRepository;	

	public CustomUserDetailsService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	@Override
	public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(usernameOrEmail);//findByEmail can use username/email whatever entered
		if(user!=null) { 
			//convert this user to spring security provided user
			return new org.springframework.security.core.userdetails
					       .User(user.getEmail(),
					             user.getPassword(),
					              user.getRoles().stream()
					                             .map((role)-> new SimpleGrantedAuthority(role.getName()))
					                             .collect(Collectors.toList()));
		}else {
			throw new UsernameNotFoundException("Invalid username or password");
		}			                              
		
	}
	/*
	 * UserDetailsService interface is having loadUserByUsername(String username)
	 * method through which we can load data of user from the database by the given
	 * username as this method argument
	 */
}
