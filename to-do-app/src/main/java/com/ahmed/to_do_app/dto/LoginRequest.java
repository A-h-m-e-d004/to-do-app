package com.ahmed.to_do_app.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

		@NotBlank
		String username,

		@NotBlank
		String password
) {
}
