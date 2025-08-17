package com.raw.database.service;
import com.raw.database.model.PsychProfile;
import java.util.List; import java.util.Optional;
public interface PsychProfileService {
    List<PsychProfile> getAll();
    Optional<PsychProfile> getById(Integer id);
    PsychProfile save(PsychProfile v);
    PsychProfile update(Integer id, PsychProfile v);
    void delete(Integer id);
}