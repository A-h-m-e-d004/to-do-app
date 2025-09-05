package com.ahmed.to_do_app.controller;

import com.ahmed.to_do_app.config.JwtUtil;
import com.ahmed.to_do_app.dto.JwtResponse;
import com.ahmed.to_do_app.dto.LoginRequest;
import com.ahmed.to_do_app.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final JwtUtil jwtUtil;

	public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){
		var user = userRepository.findByUsername(request.username());
		if (user.isEmpty()){
			return ResponseEntity.status(401).body("user not found");
		}
		if(passwordEncoder.matches(request.password(), user.get().getPassword())){
			String token = jwtUtil.generateToken(request.username());
			return ResponseEntity.status(200).body(new JwtResponse(token));
		}
		else{
			return ResponseEntity.badRequest().body("wrong password");
		}
	}
}
