package com.ahmed.to_do_app.mapper;

import com.ahmed.to_do_app.dto.UserDto;
import com.ahmed.to_do_app.dto.UserResponseDto;
import com.ahmed.to_do_app.model.Role;
import com.ahmed.to_do_app.model.Task;
import com.ahmed.to_do_app.model.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Component
public class UserMapper {

	public User toUser(UserDto userDto){
		User user = new User();
		user.setUsername(userDto.username());
		user.setEmail(userDto.email());
		user.setPassword(userDto.password());

		return user;
	}

	public UserResponseDto toUserResponseDto(User user){
		return new UserResponseDto(user.getId(), user.getUsername(), user.getTasks(), user.getRoles());
	}

	public User toUser(UserResponseDto userResponseDto){
		User user = new User();
		user.setId(userResponseDto.id());
		user.setUsername(userResponseDto.username());
		user.setRoles(userResponseDto.roles());
		user.setTasks(userResponseDto.tasks());

		return user;
	}
}
