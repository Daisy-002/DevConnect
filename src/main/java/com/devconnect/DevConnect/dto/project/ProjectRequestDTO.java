package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

// Used for POST (create) and PUT (full update) - the fields are the same.
public class ProjectRequestDTO {
    @NotBlank public String title;
    @NotBlank public String description;
    public String githubUrl;
    @NotNull public Long ownerId;       // id of an existing developer
    public List<String> skills;         // tech stack as skill names
}
