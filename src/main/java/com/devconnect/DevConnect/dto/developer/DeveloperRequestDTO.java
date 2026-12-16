package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

import java.util.List;

// Used for POST (create) and PUT (full update) - the fields are the same.
public class DeveloperRequestDTO {
    @NotBlank @Size(min = 2, max = 100) public String name;
    @NotBlank @Email public String email;
    @NotBlank @Pattern(regexp = "^\\+[1-9]\\d{6,14}$", message = "Use format +919876543210") public String phoneNumber;
    @NotBlank @Size(max = 2000) public String bio;
    @URL public String githubUrl;
    @URL public String linkedinUrl;
    @NotNull @Min(0) @Max(60) public Double yearsOfExperience;
    public List<String> skills;   // skill names, e.g. ["Java", "Spring"]
}
