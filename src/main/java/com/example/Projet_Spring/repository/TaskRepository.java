package com.example.Projet_Spring.repository;



import com.example.Projet_Spring.model.Task;
import com.example.Projet_Spring.model.Statut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {


    List<Task> findByUserStory_Id(Long userStoryId);


    List<Task> findByStatut(Statut statut);


    List<Task> findByUserStory_IdAndUser_Id(Long userStoryId, Long userId);


    List<Task> findByUserStory_Sprint_Id(Long sprintId);


    List<Task> findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String titre, String desc);
}

