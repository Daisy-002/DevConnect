package com.devconnect.DevConnect.dto.developer;

import java.util.List;

// Used for PATCH. Every field is optional.
// A missing field AND an explicit null both mean "leave unchanged".
public class DeveloperPatchDTO {
    public String name, email, phoneNumber, bio, githubUrl, linkedinUrl;
    public Double yearsOfExperience;
    public List<String> skills;
}
