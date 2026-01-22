package com.example.Projet_Spring.mapper;

import com.example.Projet_Spring.dto.*;
import com.example.Projet_Spring.model.ProductBacklog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductBacklogMapper {

    ProductBacklogMapper INSTANCE = Mappers.getMapper(ProductBacklogMapper.class);

    // ProductBacklog → ProductBacklogResponseDTO
    @Mapping(target = "totalUserStories", expression = "java(productBacklog.getUserStories().size())")
    @Mapping(target = "totalEpics", expression = "java(productBacklog.getEpics().size())")
    ProductBacklogResponseDTO toResponseDTO(ProductBacklog productBacklog);

    // ProductBacklogRequestDTO → ProductBacklog
    ProductBacklog toEntity(ProductBacklogRequestDTO dto);

    // ProductBacklog → ProductBacklogDetailsDTO
    @Mapping(source = "epics", target = "epics")
    @Mapping(source = "userStories", target = "userStories")
    ProductBacklogDetailsDTO toDetailsDTO(ProductBacklog productBacklog);
}
