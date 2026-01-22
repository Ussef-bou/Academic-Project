package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.TaskRequestDTO;
import com.example.Projet_Spring.model.Statut;
import com.example.Projet_Spring.model.Task;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.model.User;
import com.example.Projet_Spring.repository.TaskRepository;
import com.example.Projet_Spring.service.interfaces.TaskService;
import com.example.Projet_Spring.service.interfaces.UserService;
import com.example.Projet_Spring.service.interfaces.UserStoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryService userStoryService;
    private final UserService userService;

    public TaskServiceImpl(TaskRepository taskRepository,
                           UserStoryService userStoryService,
                           UserService userService) {
        this.taskRepository = taskRepository;
        this.userStoryService = userStoryService;
        this.userService = userService;
    }

    @Override
    public Task createTask(Long userStoryId, TaskRequestDTO dto) {
        UserStory us = userStoryService.getUserStoryById(userStoryId);

        Task task = new Task();
        task.setTitre(dto.getTitre());
        task.setDescription(dto.getDescription());
        task.setStatut(null); // par défaut ou TO_DO
        task.setUserStory(us);

        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Long taskId, TaskRequestDTO dto) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task introuvable"));

        task.setTitre(dto.getTitre());
        task.setDescription(dto.getDescription());

        return taskRepository.save(task);
    }
    @Override
    public Task updateTaskStatus(Long taskId, Statut newStatus) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task introuvable"));
        task.setStatut(newStatus);
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    @Override
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElse(null);
    }

    @Override
    public List<Task> getTasksByUserStory(Long userStoryId) {
        return taskRepository.findByUserStory_Id(userStoryId);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
