package com.example.Projet_Spring.repository;



import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.SprintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {


    Sprint findByNom(String nom);


    List<Sprint> findByStartDateBetween(LocalDate start, LocalDate end);


    List<Sprint> findByDescriptionContainingIgnoreCase(String keyword);

    List<Sprint> findByProductBacklog_Id(Long productBacklogId);

    Optional<Sprint> findByProductBacklog_IdAndStatut(Long productBacklogId, SprintStatus statut);

    boolean existsByProductBacklog_IdAndStatut(Long productBacklogId, SprintStatus statut);
}

