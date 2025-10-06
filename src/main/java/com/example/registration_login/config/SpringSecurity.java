package com.example.registration_login.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SpringSecurity {
//	@Autowired
//	private UserDetailsService userDetailsService;// no need to inject manually from spring 6 onwards

	@Bean
	public static PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
//Configure securityFilterChain

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf().disable().authorizeHttpRequests()
		                    .requestMatchers("/register/**").permitAll()
				            .requestMatchers("/index").permitAll()
				            .requestMatchers("/users").hasRole("ADMIN")
				            .and()
				            .formLogin(form -> form.loginPage("/login")
				        		                 .loginProcessingUrl("/login")
				        		                 .defaultSuccessUrl("/users")
						                         .permitAll())
				.logout(logout -> logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout")).permitAll());
		return http.build();
	} 
	
	
	/* From spring security 6 onwards ,no need to set manually userDetailsService and passwordEncoder objects to AuthenticationManager,it is done automatically
	 * just ensure that UserDetailsService and PasswordEncoder beans should exits in application context
	 * 
	 * @Autowired public void configureGlobal(AuthenticationManagerBuilder builder)
	 * throws Exception { builder.userDetailsService(userDetailsService)
	 * .passwordEncoder(passwordEncoder()); }
	 */
		 
	

}
