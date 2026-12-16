package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    Optional<Skill> findByNameIgnoreCase(String name);

    // Finds each skill by name, or creates it if it does not exist yet
    default List<Skill> findOrCreate(List<String> names) {
        List<Skill> result = new ArrayList<>();
        if (names == null) return result;
        for (String n : names) {
            Skill s = findByNameIgnoreCase(n).orElseGet(() -> save(new Skill(n, "General")));
            if (!result.contains(s)) result.add(s);
        }
        return result;
    }
}
