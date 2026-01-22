package com.example.Projet_Spring.service.interfaces;



import com.example.Projet_Spring.dto.EpicRequestDTO;
import com.example.Projet_Spring.model.Epic;
import java.util.List;

public interface EpicService {
    Epic getDefaultEpic();
    Epic getEpicById(Long id);
    Epic createEpic(EpicRequestDTO dto);
    Epic updateEpic(Long id,EpicRequestDTO dto);
    void deleteEpic(Long id);
    List<Epic> getAllEpics();


}
