package com.own.ownbank_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.own.ownbank_backend.dto.RegisterRequest;
import com.own.ownbank_backend.entity.User;
import com.own.ownbank_backend.enums.Role;
import com.own.ownbank_backend.repository.UserRepository;

@Service
public class AuthService {
	@Autowired
 UserRepository useRepo;
	@Autowired
 PasswordEncoder passen;
 public String register(RegisterRequest reg) {
	 if(useRepo.existsByEmail(reg.getEmail())) {
		 return "User is already registered";
		 
	 }
	 User us = new User(
	            reg.getFirstName(),
	            reg.getLastName(),
	            reg.getEmail(),
	            passen.encode(reg.getPassword()),
	            Role.ROLE_CUSTOMER
	        );
	 
	       useRepo.save(us);
	       return "User registered successfully";
 }



	

}
