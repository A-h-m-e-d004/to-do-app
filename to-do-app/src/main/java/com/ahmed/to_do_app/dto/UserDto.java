package com.ahmed.to_do_app.dto;


import jakarta.validation.constraints.NotNull;

public record UserDto(

		@NotNull(message = "the username should be not empty")
		String username,

		@NotNull(message = "the email should be not empty")
		String email,

		@NotNull(message = "the password should be not empty")
		String password
) {
}
