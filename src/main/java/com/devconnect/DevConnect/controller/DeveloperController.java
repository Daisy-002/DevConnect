package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    public List<DeveloperResponseDTO> getDevelopers() {
        return developerService.getAllDevelopers();
    }

    @GetMapping("/{id}")
    public DeveloperResponseDTO getDeveloperById(@PathVariable Long id) {
        return developerService.getDeveloperById(id);
    }

    @GetMapping("/search")
    public List<DeveloperResponseDTO> getDeveloperBySkill(@RequestParam String skill) {
        return developerService.getDevelopersBySkill(skill);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DeveloperResponseDTO createDeveloper(@Valid @RequestBody DeveloperRequestDTO dto) {
        return developerService.createDeveloper(dto);
    }

    @PutMapping("/{id}")
    public DeveloperResponseDTO replaceDeveloper(@PathVariable Long id, @Valid @RequestBody DeveloperRequestDTO dto) {
        return developerService.replaceDeveloper(id, dto);
    }

    @PatchMapping("/{id}")
    public DeveloperResponseDTO updateDeveloper(@PathVariable Long id, @RequestBody DeveloperPatchDTO dto) {
        return developerService.updateDeveloper(id, dto);
    }
}
