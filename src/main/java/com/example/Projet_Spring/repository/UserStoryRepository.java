package com.example.Projet_Spring.repository;



import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.model.Statut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {


    List<UserStory> findByEpic_Id(Long epicId);
    List<UserStory> findByEpic_Titre(String epicTitre);
    List<UserStory> findByConcernedActorIgnoreCase(String concernedActor);


    List<UserStory> findByAuthor_Id(Long authorId);


    List<UserStory> findByAuthor_IdAndStatut(Long authorId, Statut statut);


    List<UserStory> findByEpic_IdAndAuthor_IdAndStatut(Long epicId, Long authorId, Statut statut);


    List<UserStory> findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String titre, String desc);
}
