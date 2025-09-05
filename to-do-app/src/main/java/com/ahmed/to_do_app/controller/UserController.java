package com.ahmed.to_do_app.controller;

import com.ahmed.to_do_app.dto.UserDto;
import com.ahmed.to_do_app.dto.UserResponseDto;
import com.ahmed.to_do_app.model.User;
import com.ahmed.to_do_app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	public ResponseEntity<String> saveUser(@Valid @RequestBody UserDto user){
		User saved = userService.saveUser(user);
		return ResponseEntity.status(201).body("User saved");
	}

	@GetMapping("/{username}")
	public Optional<UserResponseDto> findUserByUsername(@PathVariable String username){
		return userService.findUserByUsername(username);
	}

	@GetMapping
	public List<UserResponseDto> findAllUser(){
		return userService.findAllUsers();
	}

}
