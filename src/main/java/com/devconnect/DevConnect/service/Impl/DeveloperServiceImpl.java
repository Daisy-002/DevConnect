package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long id) {
        return DeveloperResponseDTO.from(find(id));
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();
    }

    @Override
    public DeveloperResponseDTO createDeveloper(DeveloperRequestDTO dto) {
        if (developerRepository.existsByEmailOrPhoneNumber(dto.email, dto.phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email or phone already used");
        }
        Developer d = new Developer();
        copy(d, dto);
        return DeveloperResponseDTO.from(developerRepository.save(d));
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long id, DeveloperRequestDTO dto) {
        Developer d = find(id);
        checkDuplicate(dto.email, dto.phoneNumber, id);
        copy(d, dto);   // every field is overwritten; id and createdAt are never touched
        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(d));
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(Long id, DeveloperPatchDTO dto) {
        Developer d = find(id);
        checkDuplicate(dto.email, dto.phoneNumber, id);
        if (dto.name != null) d.setName(dto.name);
        if (dto.email != null) d.setEmail(dto.email);
        if (dto.phoneNumber != null) d.setPhoneNumber(dto.phoneNumber);
        if (dto.bio != null) d.setBio(dto.bio);
        if (dto.githubUrl != null) d.setGitHubURL(dto.githubUrl);
        if (dto.linkedinUrl != null) d.setLinkedInURL(dto.linkedinUrl);
        if (dto.yearsOfExperience != null) d.setYearsOfExperience(dto.yearsOfExperience);
        if (dto.skills != null) d.setSkills(skillRepository.findOrCreate(dto.skills));
        return DeveloperResponseDTO.from(developerRepository.saveAndFlush(d));
    }

    private Developer find(Long id) {
        return developerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }

    // 409 if another developer already uses this email or phone (null = field not sent)
    private void checkDuplicate(String email, String phone, Long id) {
        if ((email != null && developerRepository.existsByEmailAndDeveloperIdNot(email, id))
                || (phone != null && developerRepository.existsByPhoneNumberAndDeveloperIdNot(phone, id))) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email or phone already used");
        }
    }

    private void copy(Developer d, DeveloperRequestDTO dto) {
        d.setName(dto.name);
        d.setEmail(dto.email);
        d.setPhoneNumber(dto.phoneNumber);
        d.setBio(dto.bio);
        d.setGitHubURL(dto.githubUrl);
        d.setLinkedInURL(dto.linkedinUrl);
        d.setYearsOfExperience(dto.yearsOfExperience);
        d.setSkills(skillRepository.findOrCreate(dto.skills));
    }
}
