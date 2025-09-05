package com.ahmed.to_do_app.dto;

import com.ahmed.to_do_app.model.Role;
import com.ahmed.to_do_app.model.Task;

import java.util.List;
import java.util.Set;

public record UserResponseDto(
		Long id,
		String username,
		List<Task> tasks,
		Set<Role> roles
) {
}
