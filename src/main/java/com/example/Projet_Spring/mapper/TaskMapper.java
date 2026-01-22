package com.example.Projet_Spring.mapper;

import com.example.Projet_Spring.dto.TaskRequestDTO;
import com.example.Projet_Spring.dto.TaskResponseDTO;
import com.example.Projet_Spring.model.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(target = "userStory", ignore = true) // sera lié dans le service
    @Mapping(target = "assignee", ignore = true)  // sera lié dans le service
    Task toEntity(TaskRequestDTO dto);

    @Mapping(target = "userStoryId", source = "userStory.id")
    @Mapping(target = "assigneeId", source = "assignee.id")
    @Mapping(target = "assigneeUsername", source = "assignee.username")
    TaskResponseDTO toResponseDTO(Task task);
}
