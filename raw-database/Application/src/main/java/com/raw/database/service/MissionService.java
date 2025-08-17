package com.raw.database.service;
import com.raw.database.model.Mission;
import java.util.List; import java.util.Optional;
public interface MissionService {
    List<Mission> getAll();
    Optional<Mission> getById(Integer id);
    Mission save(Mission v);
    Mission update(Integer id, Mission v);
    void delete(Integer id);
}