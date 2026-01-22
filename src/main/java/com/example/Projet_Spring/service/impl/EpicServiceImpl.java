package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.EpicRequestDTO;
import com.example.Projet_Spring.model.Epic;
import com.example.Projet_Spring.repository.EpicRepository;
import com.example.Projet_Spring.service.interfaces.EpicService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EpicServiceImpl implements EpicService {

    private static final String DEFAULT_EPIC_TITLE = "Sans Epic";
    private final EpicRepository epicRepository;

    public EpicServiceImpl(EpicRepository epicRepository) {
        this.epicRepository = epicRepository;
    }

    @Override
    public Epic getDefaultEpic() {
        return epicRepository.findByTitre(DEFAULT_EPIC_TITLE)
                .orElseGet(() -> {
                    Epic epic = new Epic();
                    epic.setTitre(DEFAULT_EPIC_TITLE);
                    epic.setDescription("User Stories non rattachées à un Epic");
                    epic.setDefault(true);
                    return epicRepository.save(epic);
                });
    }

    @Override
    public Epic getEpicById(Long id) {
        return epicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Epic non trouvé"));
    }

    @Override
    public Epic createEpic(EpicRequestDTO dto) {
        Epic epic = new Epic();
        epic.setTitre(dto.getTitre());
        epic.setDescription(dto.getDescription());
        epic.setDefault(false);
        return epicRepository.save(epic);
    }

    @Override
    public Epic updateEpic(Long id, EpicRequestDTO dto) {
        Epic epic = getEpicById(id);
        epic.setTitre(dto.getTitre());
        epic.setDescription(dto.getDescription());
        return epicRepository.save(epic);
    }

    @Override
    public void deleteEpic(Long id) {
        epicRepository.deleteById(id);
    }

    @Override
    public List<Epic> getAllEpics() {
        return epicRepository.findAll();
    }
}
