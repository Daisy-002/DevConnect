package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;

import java.time.LocalDateTime;
import java.util.List;

public class DeveloperResponseDTO {
    public Long id;
    public String name, email, bio, githubUrl, linkedinUrl;
    public Double yearsOfExperience;
    public List<String> skills;          // skill names only
    public int activeProjectCount;       // computed, not a column
    public LocalDateTime createdAt, updatedAt;

    public static DeveloperResponseDTO from(Developer d) {
        DeveloperResponseDTO r = new DeveloperResponseDTO();
        r.id = d.getDeveloperId();
        r.name = d.getName();
        r.email = d.getEmail();
        r.bio = d.getBio();
        r.githubUrl = d.getGitHubURL();
        r.linkedinUrl = d.getLinkedInURL();
        r.yearsOfExperience = d.getYearsOfExperience();
        r.skills = d.getSkills() == null ? List.of() : d.getSkills().stream().map(Skill::getName).sorted().toList();
        r.activeProjectCount = d.getActiveProjectCount();
        r.createdAt = d.getCreatedAt();
        r.updatedAt = d.getUpdatedAt();
        return r;
    }
}
