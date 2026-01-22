package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.ProductBacklogRequestDTO;
import com.example.Projet_Spring.dto.UserStoryInBacklogDTO;
import com.example.Projet_Spring.model.ProductBacklog;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.repository.ProductBacklogRepository;
import com.example.Projet_Spring.repository.UserStoryRepository;
import com.example.Projet_Spring.service.UserStoryActorExtractor;
import com.example.Projet_Spring.service.interfaces.EpicService;
import com.example.Projet_Spring.service.interfaces.ProductBacklogService;
import com.example.Projet_Spring.service.interfaces.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class ProductBacklogServiceImpl implements ProductBacklogService {

    private final ProductBacklogRepository repository;
    private final UserStoryRepository userStoryRepository;
    private final EpicService epicService;
    private final UserService userService;
    private final UserStoryActorExtractor extractor;

    public ProductBacklogServiceImpl(
            ProductBacklogRepository repository,
            UserStoryRepository userStoryRepository,
            EpicService epicService,
            UserService userService,
            UserStoryActorExtractor extractor
    ) {
        this.repository = repository;
        this.userStoryRepository = userStoryRepository;
        this.epicService = epicService;
        this.userService = userService;
        this.extractor = extractor;
    }

    @Override
    public ProductBacklog create(ProductBacklogRequestDTO dto) {
        ProductBacklog pb = new ProductBacklog();
        pb.setNom(dto.getNom());
        return repository.save(pb);
    }
    @Override
    public UserStory createUserStoryInBacklog(Long backlogId, UserStoryInBacklogDTO dto) {
        ProductBacklog pb = getById(backlogId);

        UserStory us = new UserStory();
        us.setTitre(dto.getTitre());
        us.setDescription(dto.getDescription());
        us.setPriority(dto.getPriorite());
        us.setAuthor(userService.getUserById(dto.getAuthorId()));

        // Si Epic fourni, on le prend sinon on met l’Epic par défaut
        if (dto.getEpicId() != null) {
            us.setEpic(epicService.getEpicById(dto.getEpicId()));
        } else {
            us.setEpic(epicService.getDefaultEpic());
        }

        // Lier la US au Product Backlog
        us.setProductBacklog(pb);

        // Extraire concernedActor depuis la description
        String actor = extractor.extractActor(us.getDescription());
        us.setConcernedActor(actor);

        return userStoryRepository.save(us);
    }

    @Override
    public ProductBacklog update(Long id, ProductBacklogRequestDTO dto) {
        ProductBacklog pb = getById(id);
        pb.setNom(dto.getNom());
        return repository.save(pb);
    }

    @Override
    public ProductBacklog getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Backlog introuvable"));
    }

    @Override
    public List<ProductBacklog> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<UserStory> getUserStories(Long productBacklogId) {
        return getById(productBacklogId).getUserStories();
    }

    @Override
    public List<UserStory> getUserStoriesSortedByPriority(Long productBacklogId) {
        return getById(productBacklogId).getUserStories()
                .stream()
                .sorted(Comparator.comparing(UserStory::getPriority))
                .toList();
    }
}
