package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.ProductBacklogRequestDTO;
import com.example.Projet_Spring.dto.UserStoryInBacklogDTO;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.model.ProductBacklog;
import com.example.Projet_Spring.service.interfaces.ProductBacklogService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs")
public class ProductBacklogController {

    private final ProductBacklogService service;

    public ProductBacklogController(ProductBacklogService service) {
        this.service = service;
    }
    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PostMapping
    public ProductBacklog create(@RequestBody ProductBacklogRequestDTO dto) {
        return service.create(dto);
    }
    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PutMapping("/{id}")
    public ProductBacklog update(@PathVariable Long id, @RequestBody ProductBacklogRequestDTO dto) {
        return service.update(id, dto);
    }
    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PostMapping("/{id}/user-stories")
    public UserStory addUserStoryToBacklog(@PathVariable Long id,
                                           @RequestBody UserStoryInBacklogDTO dto) {
        return service.createUserStoryInBacklog(id, dto);
    }

    @GetMapping("/{id}")
    public ProductBacklog getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ProductBacklog> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/user-stories")
    public List<UserStory> getUserStories(@PathVariable Long id) {
        return service.getUserStories(id);
    }

    @GetMapping("/{id}/user-stories/sorted")
    public List<UserStory> getUserStoriesSorted(@PathVariable Long id) {
        return service.getUserStoriesSortedByPriority(id);
    }
}
