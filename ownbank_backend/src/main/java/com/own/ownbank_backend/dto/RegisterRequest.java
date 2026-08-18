package com.own.ownbank_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data

public class RegisterRequest {
	@NotBlank(message = "please enter  name")
     @Size(min = 4)
	private String firstName;
	@NotNull(message = "please enter  name")
    @Size(min = 4)
	private String lastName;
	@Email
	@NotNull(message="please enter email")
	private String email;
	@NotNull(message = "please enter password")
	@Size(min=8)
	private String password;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
