package com.own.ownbank_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.own.ownbank_backend.dto.RegisterRequest;
import com.own.ownbank_backend.service.AuthService;

import jakarta.validation.Valid;


@RequestMapping("/api")
@RestController
public class AuthController {
	@Autowired
	AuthService service;
	 
	@PostMapping("/auth")
	
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest req){
		String s=service.register(req);
		if("User is already registered".equals(s)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(s);
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(s);
	}
	
	

}
