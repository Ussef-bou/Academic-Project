package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.EpicRequestDTO;
import com.example.Projet_Spring.dto.EpicResponseDTO;
import com.example.Projet_Spring.mapper.EpicMapper;
import com.example.Projet_Spring.service.interfaces.EpicService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epics")
public class EpicController {

    private final EpicService epicService;
    private final EpicMapper epicMapper;

    public EpicController(EpicService epicService, EpicMapper epicMapper) {
        this.epicService = epicService;
        this.epicMapper = epicMapper;
    }

    @PreAuthorize("hasRole('PRODUCT_OWNER')")
    @PostMapping
    public EpicResponseDTO createEpic(@RequestBody EpicRequestDTO dto) {
        return epicMapper.toResponseDTO(
                epicService.createEpic(dto)
        );
    }


    @GetMapping("/{id}")
    public EpicResponseDTO getEpic(@PathVariable Long id) {
        return epicMapper.toResponseDTO(
                epicService.getEpicById(id)
        );
    }

    // ✅ Récupérer tous les Epics
    @GetMapping
    public List<EpicResponseDTO> getAllEpics() {
        return epicService.getAllEpics()
                .stream()
                .map(epicMapper::toResponseDTO)
                .toList();
    }

    // ✅ Epic par défaut ("Sans Epic")
    @GetMapping("/default")
    public EpicResponseDTO getDefaultEpic() {
        return epicMapper.toResponseDTO(
                epicService.getDefaultEpic()
        );
    }

    // ✅ Mise à jour Epic
    @PutMapping("/{id}")
    public EpicResponseDTO updateEpic(@PathVariable Long id,
                                      @RequestBody EpicRequestDTO dto) {
        return epicMapper.toResponseDTO(
                epicService.updateEpic(id, dto)
        );
    }

    // ✅ Suppression
    @DeleteMapping("/{id}")
    public void deleteEpic(@PathVariable Long id) {
        epicService.deleteEpic(id);
    }
}
