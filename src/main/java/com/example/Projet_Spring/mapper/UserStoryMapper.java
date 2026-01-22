package com.example.Projet_Spring.mapper;

import com.example.Projet_Spring.dto.UserStoryRequestDTO;
import com.example.Projet_Spring.dto.UserStoryResponseDTO;
import com.example.Projet_Spring.model.UserStory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserStoryMapper {

    UserStory toEntity(UserStoryRequestDTO dto);

    @Mapping(target = "concernedUser", source = "description", qualifiedByName = "extractConcernedUser")
    @Mapping(target = "epicId", expression = "java(userStory.getEpic() != null ? userStory.getEpic().getId() : null)")
    @Mapping(target = "epicName", expression = "java(userStory.getEpic() != null ? userStory.getEpic().getTitre() : null)")
    @Mapping(target = "sprintId", expression = "java(userStory.getSprint() != null ? userStory.getSprint().getId() : null)")
    UserStoryResponseDTO toResponseDTO(UserStory userStory);

    @Named("extractConcernedUser")
    default String extractConcernedUser(String description) {
        if (description == null) return null;
        String lower = description.toLowerCase();
        if (lower.contains("tant que")) {
            int start = lower.indexOf("tant que") + 9;
            int end = lower.indexOf(" ", start);
            if (end == -1) end = description.length();
            return description.substring(start, end).trim();
        }
        return null;
    }
}
