package com.raw.database.service;
import com.raw.database.model.PhysicalStats;
import java.util.List; import java.util.Optional;
public interface PhysicalStatsService {
    List<PhysicalStats> getAll();
    Optional<PhysicalStats> getById(Integer id);
    PhysicalStats save(PhysicalStats v);
    PhysicalStats update(Integer id, PhysicalStats v);
    void delete(Integer id);
}