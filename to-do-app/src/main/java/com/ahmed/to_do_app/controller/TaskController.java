package com.ahmed.to_do_app.controller;

import com.ahmed.to_do_app.mapper.UserMapper;
import com.ahmed.to_do_app.model.Task;
import com.ahmed.to_do_app.service.TaskService;
import com.ahmed.to_do_app.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping("/{username}")
	public ResponseEntity<Task> addTask(@PathVariable String username ,@RequestBody Task task){
		Task saved = taskService.addTask(username ,task);
		return ResponseEntity.status(201).body(saved);
	}

	@GetMapping("/{username}")
	public List<Task> findTaskByUser(@PathVariable String username){
		return taskService.findTaskByUser(username);
	}

	@GetMapping
	public List<Task> findAllTasks(){
		return taskService.findAllTasks();
	}

	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id){
		taskService.deleteTask(id);
		return "Task removed successfully";
	}
}
