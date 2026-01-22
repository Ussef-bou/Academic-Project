package com.example.Projet_Spring.service.interfaces;

import com.example.Projet_Spring.dto.TaskRequestDTO;
import com.example.Projet_Spring.model.Statut;
import com.example.Projet_Spring.model.Task;

import java.util.List;

public interface TaskService {

    Task createTask(Long userStoryId, TaskRequestDTO dto);

    Task updateTask(Long taskId, TaskRequestDTO dto);

    void deleteTask(Long taskId);

    Task getTaskById(Long taskId);
    Task updateTaskStatus(Long taskId, Statut newStatus);

    List<Task> getTasksByUserStory(Long userStoryId);

    List<Task> getAllTasks();
}
