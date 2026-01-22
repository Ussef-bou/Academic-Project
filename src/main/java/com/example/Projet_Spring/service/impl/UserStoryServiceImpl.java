package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.UserStoryRequestDTO;
import com.example.Projet_Spring.model.ProductBacklog;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.repository.UserStoryRepository;
import com.example.Projet_Spring.service.UserStoryActorExtractor;
import com.example.Projet_Spring.service.interfaces.EpicService;
import com.example.Projet_Spring.service.interfaces.ProductBacklogService;
import com.example.Projet_Spring.service.interfaces.UserService;
import com.example.Projet_Spring.service.interfaces.UserStoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserStoryServiceImpl implements UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final EpicService epicService;
    private final UserStoryActorExtractor extractor;
    private final ProductBacklogService productBacklogService;
    private final UserService userService;

    public UserStoryServiceImpl(UserStoryRepository userStoryRepository,
                                UserStoryActorExtractor extractor,
                                EpicService epicService,ProductBacklogService productBacklogService,UserService userService) {
        this.userStoryRepository = userStoryRepository;
        this.epicService = epicService;
        this.extractor = extractor;
        this.productBacklogService = productBacklogService;
        this.userService = userService;
    }

    @Override
    public UserStory createUserStory(UserStoryRequestDTO dto) {
        UserStory userStory = new UserStory();
        userStory.setTitre(dto.getTitre());
        userStory.setDescription(dto.getDescription());
        userStory.setPriority(dto.getPriority());

        // Gérer l'Epic par défaut si null
        if (dto.getEpicId() != null) {
            userStory.setEpic(epicService.getEpicById(dto.getEpicId()));
        } else {
            // Récupérer l'Epic par défaut pour le ProductBacklog associé
            userStory.setEpic(epicService.getDefaultEpic());
        }

        // Extraire l'acteur concerné
        String actor = extractor.extractActor(userStory.getDescription());
        userStory.setConcernedActor(actor);

        return userStoryRepository.save(userStory);
    }

    @Override
    public UserStory updateUserStory(Long id, UserStoryRequestDTO dto) {
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("UserStory non trouvée"));

        userStory.setTitre(dto.getTitre());
        userStory.setDescription(dto.getDescription());
        userStory.setPriority(dto.getPriority());

        // Mise à jour Epic
        if (dto.getEpicId() != null) {
            userStory.setEpic(epicService.getEpicById(dto.getEpicId()));
        } else if (userStory.getEpic() == null) {
            userStory.setEpic(epicService.getDefaultEpic());
        }

        // Mise à jour acteur concerné
        String actor = extractor.extractActor(userStory.getDescription());
        userStory.setConcernedActor(actor);

        return userStoryRepository.save(userStory);
    }
    @Override
    public UserStory createUserStoryInBacklog(Long backlogId, UserStoryRequestDTO dto) {
        ProductBacklog pb = productBacklogService.getById(backlogId);

        UserStory us = new UserStory();
        us.setTitre(dto.getTitre());
        us.setDescription(dto.getDescription());
        us.setPriority(dto.getPriority());
        us.setAuthor(userService.getUserById(dto.getAuthorId()));

        // Epic par défaut si null
        if (dto.getEpicId() != null) {
            us.setEpic(epicService.getEpicById(dto.getEpicId()));
        } else {
            us.setEpic(epicService.getDefaultEpic());
        }

        us.setProductBacklog(pb);

        // Extraire concernedActor depuis la description
        us.setConcernedActor(extractor.extractActor(us.getDescription()));

        return userStoryRepository.save(us);
    }

    @Override
    public void deleteUserStory(Long id) {
        userStoryRepository.deleteById(id);
    }

    @Override
    public UserStory getUserStoryById(Long id) {
        return userStoryRepository.findById(id).orElse(null);
    }

    @Override
    public List<UserStory> getAllUserStories() {
        return userStoryRepository.findAll();
    }

    @Override
    public List<UserStory> getUserStoriesByAuthor(Long authorId) {
        return userStoryRepository.findByAuthor_Id(authorId);
    }

    @Override
    public List<UserStory> getUserStoriesByEpic(Long epicId) {
        return userStoryRepository.findByEpic_Id(epicId);
    }

    @Override
    public List<UserStory> getUserStoriesByConcernedActor(String actor) {
        return userStoryRepository.findByConcernedActorIgnoreCase(actor);
    }
}
