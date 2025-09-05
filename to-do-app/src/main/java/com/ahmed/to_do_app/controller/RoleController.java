package com.ahmed.to_do_app.controller;

import com.ahmed.to_do_app.model.Role;
import com.ahmed.to_do_app.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	private final RoleService roleService;

	public RoleController(RoleService roleService) {
		this.roleService = roleService;
	}

	@PostMapping
	public ResponseEntity<Role> addRole(@RequestBody Role role){
		Role saved = roleService.addRole(role);
		return ResponseEntity.status(201).body(saved);
	}

	@GetMapping
	public List<Role> findAllRoles(){
		return roleService.findAllRoles();
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id){
		roleService.delete(id);
	}

	@PostMapping("/{roleName}/users/{username}")
	public ResponseEntity<String> assignRoleToUser(@PathVariable String roleName, @PathVariable String username){
		roleService.assignRoleToUser(username, roleName);
		return ResponseEntity.ok("Role assigned successfully");
	}
}
