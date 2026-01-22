package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.UserStoryRequestDTO;
import com.example.Projet_Spring.dto.UserStoryResponseDTO;
import com.example.Projet_Spring.mapper.UserStoryMapper;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.service.interfaces.UserStoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@PreAuthorize("hasRole('PRODUCT_OWNER')")
@RestController
@RequestMapping("/api/user-stories")
public class UserStoryController {

    private final UserStoryService userStoryService;
    private final UserStoryMapper userStoryMapper;

    public UserStoryController(UserStoryService userStoryService,
                               UserStoryMapper userStoryMapper) {
        this.userStoryService = userStoryService;
        this.userStoryMapper = userStoryMapper;
    }
    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PostMapping
    public UserStoryResponseDTO createUserStory(@RequestBody UserStoryRequestDTO dto) {
        UserStory us = userStoryService.createUserStory(dto);
        return userStoryMapper.toResponseDTO(us);
    }

    @GetMapping("/{id}")
    public UserStoryResponseDTO getUserStory(@PathVariable Long id) {
        UserStory us = userStoryService.getUserStoryById(id);
        return userStoryMapper.toResponseDTO(us);
    }

    @GetMapping
    public List<UserStoryResponseDTO> getAllUserStories() {
        return userStoryService.getAllUserStories()
                .stream()
                .map(userStoryMapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/author/{authorId}")
    public List<UserStoryResponseDTO> getUserStoriesByAuthor(@PathVariable Long authorId) {
        return userStoryService.getUserStoriesByAuthor(authorId)
                .stream()
                .map(userStoryMapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/epic/{epicId}")
    public List<UserStoryResponseDTO> getUserStoriesByEpic(@PathVariable Long epicId) {
        return userStoryService.getUserStoriesByEpic(epicId)
                .stream()
                .map(userStoryMapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/concerned/{actor}")
    public List<UserStoryResponseDTO> getByConcernedActor(@PathVariable String actor) {
        return userStoryService.getUserStoriesByConcernedActor(actor)
                .stream()
                .map(userStoryMapper::toResponseDTO)
                .toList();
    }

    @PutMapping("/{id}")
    public UserStoryResponseDTO updateUserStory(@PathVariable Long id,
                                                @RequestBody UserStoryRequestDTO dto) {
        UserStory us = userStoryService.updateUserStory(id, dto);
        return userStoryMapper.toResponseDTO(us);
    }

    @DeleteMapping("/{id}")
    public void deleteUserStory(@PathVariable Long id) {
        userStoryService.deleteUserStory(id);
    }
}
