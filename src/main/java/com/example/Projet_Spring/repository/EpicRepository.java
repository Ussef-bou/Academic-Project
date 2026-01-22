package com.example.Projet_Spring.repository;



import com.example.Projet_Spring.model.Epic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {

    Optional<Epic> findByTitre(String titre);


    List<Epic> findByTitreContainingIgnoreCase(String keyword);
    List<Epic> findByProductBacklogIdAndIsDefaultTrue(Long productBacklogId);


    List<Epic> findByDescriptionContainingIgnoreCase(String keyword);
}
