package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.TaskRequestDTO;
import com.example.Projet_Spring.dto.TaskResponseDTO;
import com.example.Projet_Spring.mapper.TaskMapper;
import com.example.Projet_Spring.model.Statut;
import com.example.Projet_Spring.model.Task;
import com.example.Projet_Spring.service.interfaces.TaskService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@PreAuthorize("hasRole('DEVELOPER')")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }
    @PreAuthorize("hasRole('DEVELOPER')")
    @PostMapping("/user-story/{usId}")
    public TaskResponseDTO createTask(@PathVariable Long usId,
                                      @RequestBody TaskRequestDTO dto) {
        Task task = taskService.createTask(usId, dto);
        return taskMapper.toResponseDTO(task);
    }
    @PreAuthorize("hasRole('DEVELOPER')")
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,
                                      @RequestBody TaskRequestDTO dto) {
        Task task = taskService.updateTask(id, dto);
        return taskMapper.toResponseDTO(task);
    }

    @GetMapping("/{id}")
    public TaskResponseDTO getTask(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return taskMapper.toResponseDTO(task);
    }

    @GetMapping("/user-story/{usId}")
    public List<TaskResponseDTO> getTasksByUserStory(@PathVariable Long usId) {
        return taskService.getTasksByUserStory(usId)
                .stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    @PatchMapping("/{id}/status")
    public TaskResponseDTO updateTaskStatus(@PathVariable Long id,
                                            @RequestParam Statut statut) {
        Task task = taskService.updateTaskStatus(id, statut);
        return taskMapper.toResponseDTO(task);
    }

    @GetMapping
    public List<TaskResponseDTO> getAllTasks() {
        return taskService.getAllTasks()
                .stream()
                .map(taskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}
