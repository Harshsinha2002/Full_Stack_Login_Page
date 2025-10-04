package com.spring.Full_Stack_Login_Page.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http
	            .authorizeHttpRequests(auth -> auth
	            	.requestMatchers("/login", "/css/**", "/js/**", "/", "/images/**", "/forgotpassword", "/signIn", "/signUp", "/getOTP/**", "/resetpassword").permitAll()
	                .anyRequest().authenticated()
	            )
	            .oauth2Login(oauth -> oauth
	                .loginPage("/")
	                .defaultSuccessUrl("/home", true)
	            )
	            .logout(logout -> logout
	            		.logoutUrl("/logout")
	            		.logoutSuccessUrl("/")
	            		.permitAll())
	        	.csrf(csrf -> csrf.disable()); // 🚨 Disable CSRF for now

	        return http.build();
	    }
	}
