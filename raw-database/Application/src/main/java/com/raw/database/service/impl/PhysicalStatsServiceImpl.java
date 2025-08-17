package com.raw.database.service.impl;
import com.raw.database.model.PhysicalStats;
import com.raw.database.repository.PhysicalStatsRepository;
import com.raw.database.service.PhysicalStatsService;
import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;

@Service
public class PhysicalStatsServiceImpl implements PhysicalStatsService {
    private final PhysicalStatsRepository repo;
    public PhysicalStatsServiceImpl(PhysicalStatsRepository repo) { this.repo = repo; }
    public List<PhysicalStats> getAll(){ return repo.findAll(); }
    public Optional<PhysicalStats> getById(Integer id){ return repo.findById(id); }
    public PhysicalStats save(PhysicalStats v){ return repo.save(v); }
    public PhysicalStats update(Integer id, PhysicalStats v)
    {
        return repo.findById(id).map(e->{ 
            e.setSpyId(v.getSpyId());
            e.setHeightCm(v.getHeightCm());
            e.setWeightKg(v.getWeightKg());
            e.setFitnessGrade(v.getFitnessGrade());
            return repo.save(e);
        }).orElseThrow(()->new RuntimeException("PhysicalStats not found: "+id));
    }
    public void delete(Integer id){ repo.deleteById(id); }
}