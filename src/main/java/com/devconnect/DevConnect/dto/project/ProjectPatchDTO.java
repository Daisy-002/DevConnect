package com.devconnect.DevConnect.dto.project;

import java.util.List;

// Used for PATCH. Every field is optional.
// A missing field AND an explicit null both mean "leave unchanged".
public class ProjectPatchDTO {
    public String title, description, githubUrl;
    public Long ownerId;
    public List<String> skills;
}
