package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.SprintProgressDTO;
import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.Statut;
import com.example.Projet_Spring.model.Task;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.repository.SprintRepository;
import com.example.Projet_Spring.repository.TaskRepository;
import com.example.Projet_Spring.service.interfaces.SprintProgressService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class SprintProgressServiceImpl implements SprintProgressService {

    private final SprintRepository sprintRepository;
    private final TaskRepository taskRepository;

    public SprintProgressServiceImpl(SprintRepository sprintRepository,
                                     TaskRepository taskRepository) {
        this.sprintRepository = sprintRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public SprintProgressDTO getSprintProgress(Long sprintId) {

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint introuvable"));

        List<UserStory> userStories = sprint.getUserStories();
        List<Task> tasks = taskRepository.findByUserStory_Sprint_Id(sprintId);

        int totalUS = userStories.size();
        int doneUS = (int) userStories.stream()
                .filter(us -> us.getStatut() == Statut.DONE)
                .count();

        int totalTasks = tasks.size();
        int doneTasks = (int) tasks.stream()
                .filter(t -> t.getStatut() == Statut.DONE)
                .count();

        double completionRate = totalTasks == 0
                ? 0
                : (doneTasks * 100.0) / totalTasks;

        SprintProgressDTO dto = new SprintProgressDTO();
        dto.setSprintId(sprintId);
        dto.setTotalUserStories(totalUS);
        dto.setDoneUserStories(doneUS);
        dto.setTotalTasks(totalTasks);
        dto.setDoneTasks(doneTasks);
        dto.setCompletionRate(completionRate);

        return dto;
    }
}

