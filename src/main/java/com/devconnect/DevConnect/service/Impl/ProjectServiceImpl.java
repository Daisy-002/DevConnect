package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository,
                              SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long id) {
        return ProjectResponseDTO.from(find(id));
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findDistinctByTechStackNameIgnoreCase(skill).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        if (!developerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found");
        }
        return projectRepository.findByOwner_DeveloperId(id).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO dto) {
        Project p = new Project();
        copy(p, dto);
        return ProjectResponseDTO.from(projectRepository.save(p));
    }

    @Override
    public ProjectResponseDTO replaceProject(Long id, ProjectRequestDTO dto) {
        Project p = find(id);
        copy(p, dto);   // every field is overwritten; id and createdAt are never touched
        return ProjectResponseDTO.from(projectRepository.save(p));
    }

    @Override
    public ProjectResponseDTO updateProject(Long id, ProjectPatchDTO dto) {
        Project p = find(id);
        if (dto.title != null) p.setProjectTitle(dto.title);
        if (dto.description != null) p.setDescription(dto.description);
        if (dto.githubUrl != null) p.setGithubUrl(dto.githubUrl);
        if (dto.ownerId != null) p.setOwner(findOwner(dto.ownerId));
        if (dto.skills != null) p.setTechStack(skillRepository.findOrCreate(dto.skills));
        return ProjectResponseDTO.from(projectRepository.save(p));
    }

    private Project find(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    }

    // Look the owner up by id before linking it to the project
    private Developer findOwner(Long ownerId) {
        return developerRepository.findById(ownerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found"));
    }

    private void copy(Project p, ProjectRequestDTO dto) {
        p.setProjectTitle(dto.title);
        p.setDescription(dto.description);
        p.setGithubUrl(dto.githubUrl);
        p.setOwner(findOwner(dto.ownerId));
        p.setTechStack(skillRepository.findOrCreate(dto.skills));
    }
}
