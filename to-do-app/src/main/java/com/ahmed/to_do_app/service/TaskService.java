package com.ahmed.to_do_app.service;

import com.ahmed.to_do_app.mapper.UserMapper;
import com.ahmed.to_do_app.model.Task;
import com.ahmed.to_do_app.model.User;
import com.ahmed.to_do_app.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	private final UserService userService;

	private final UserMapper userMapper;

	public TaskService(TaskRepository taskRepository, UserService userService, UserMapper userMapper) {
		this.taskRepository = taskRepository;
		this.userService = userService;
		this.userMapper = userMapper;
	}

	public Task addTask(String username, Task task){
		var user = userService.findUserByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		task.setUser(userMapper.toUser(user));
		return taskRepository.save(task);
	}

	public List<Task> findTaskByUser(String username){
		var user = userService.findUserByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		return taskRepository.findByUser(userMapper.toUser(user));
	}

	public List<Task> findAllTasks(){
		return taskRepository.findAll();
	}

	public void deleteTask(Long id){
		taskRepository.deleteById(id);
	}
}
