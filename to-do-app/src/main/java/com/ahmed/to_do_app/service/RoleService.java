package com.ahmed.to_do_app.service;

import com.ahmed.to_do_app.model.Role;
import com.ahmed.to_do_app.model.User;
import com.ahmed.to_do_app.repository.RoleRepository;
import com.ahmed.to_do_app.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

	private final RoleRepository roleRepository;

	private final UserRepository userRepository;

	public RoleService(RoleRepository roleRepository, UserRepository userRepository) {
		this.roleRepository = roleRepository;
		this.userRepository = userRepository;
	}

	public Role addRole(Role role){
		return roleRepository.save((role));
	}

	public List<Role> findAllRoles(){
		return roleRepository.findAll();
	}

	public void delete(Long id){
		roleRepository.deleteById(id);
	}

	public void assignRoleToUser(String username, String roleName){
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		Role role = roleRepository.findByName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));
		user.getRoles().add(role);
		userRepository.save(user);
	}
}
