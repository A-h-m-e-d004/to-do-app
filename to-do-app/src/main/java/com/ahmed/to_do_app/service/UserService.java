package com.ahmed.to_do_app.service;

import com.ahmed.to_do_app.dto.UserDto;
import com.ahmed.to_do_app.dto.UserResponseDto;
import com.ahmed.to_do_app.mapper.UserMapper;
import com.ahmed.to_do_app.model.Role;
import com.ahmed.to_do_app.model.User;
import com.ahmed.to_do_app.repository.RoleRepository;
import com.ahmed.to_do_app.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

	private final UserRepository userRepository;

	private final RoleRepository roleRepository;

	private final PasswordEncoder passwordEncoder;

	private final UserMapper userMapper;

	public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
		this.userMapper = userMapper;
	}

	public User saveUser(UserDto userDto){
		var user = userMapper.toUser(userDto);
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	public Optional<UserResponseDto> findUserByUsername(String username){
		var user = userRepository.findByUsername(username);
		if (user.isEmpty()){
			throw new RuntimeException("User not found");
		}
		return user.map(userMapper::toUserResponseDto);
	}

	public List<UserResponseDto> findAllUsers(){
		return userRepository.findAll().stream().map(userMapper::toUserResponseDto).toList();
	}


	
}
