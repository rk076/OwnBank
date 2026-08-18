package com.own.ownbank_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@EnableWebSecurity
@Configuration
public class SecurityConfig {
	@Bean
  public PasswordEncoder password() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	SecurityFilterChain securityChain(HttpSecurity http)  throws Exception{
		http.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth->auth.requestMatchers("/api/**","/api/healthcheck").permitAll()
		.anyRequest().authenticated());
		return http.build();
	}

}
