package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.*;

import java.util.List;

public interface DeveloperService {
    List<DeveloperResponseDTO> getAllDevelopers();
    DeveloperResponseDTO getDeveloperById(Long id);
    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);
    DeveloperResponseDTO createDeveloper(DeveloperRequestDTO dto);
    DeveloperResponseDTO replaceDeveloper(Long id, DeveloperRequestDTO dto);
    DeveloperResponseDTO updateDeveloper(Long id, DeveloperPatchDTO dto);
}
