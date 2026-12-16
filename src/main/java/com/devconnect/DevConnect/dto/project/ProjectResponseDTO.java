package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {
    public Long id, ownerId;
    public String title, description, githubUrl;
    public List<String> skills;
    public LocalDateTime createdAt;

    public static ProjectResponseDTO from(Project p) {
        ProjectResponseDTO r = new ProjectResponseDTO();
        r.id = p.getProjectId();
        r.title = p.getProjectTitle();
        r.description = p.getDescription();
        r.githubUrl = p.getGithubUrl();
        r.ownerId = p.getOwner().getDeveloperId();
        r.skills = p.getTechStack() == null ? List.of() : p.getTechStack().stream().map(Skill::getName).sorted().toList();
        r.createdAt = p.getCreatedAt();
        return r;
    }
}
