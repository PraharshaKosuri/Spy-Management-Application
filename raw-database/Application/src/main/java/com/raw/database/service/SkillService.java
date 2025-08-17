package com.raw.database.service;
import com.raw.database.model.Skill;
import java.util.List; import java.util.Optional;
public interface SkillService {
    List<Skill> getAll();
    Optional<Skill> getById(Integer id);
    Skill save(Skill v);
    Skill update(Integer id, Skill v);
    void delete(Integer id);
}