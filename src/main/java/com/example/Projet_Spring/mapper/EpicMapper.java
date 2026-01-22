package com.example.Projet_Spring.mapper;



import com.example.Projet_Spring.dto.EpicResponseDTO;
import com.example.Projet_Spring.model.Epic;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserStoryMapper.class)
public interface EpicMapper {

    @Mapping(target = "userStories", source = "userStories")
    EpicResponseDTO toResponseDTO(Epic epic);
}

