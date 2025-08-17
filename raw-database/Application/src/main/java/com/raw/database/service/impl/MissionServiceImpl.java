package com.raw.database.service.impl;
import com.raw.database.model.Mission;
import com.raw.database.repository.MissionRepository;
import com.raw.database.service.MissionService;
import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;

@Service
public class MissionServiceImpl implements MissionService {
    private final MissionRepository repo;
    public MissionServiceImpl(MissionRepository repo) { this.repo = repo; }
    public List<Mission> getAll(){ return repo.findAll(); }
    public Optional<Mission> getById(Integer id){ return repo.findById(id); }
    public Mission save(Mission v){ return repo.save(v); }
    public Mission update(Integer id, Mission v)
    {
        return repo.findById(id).map(e->{ 
            e.setTitle(v.getTitle());
            e.setStatus(v.getStatus());
            e.setCountry(v.getCountry());
            e.setStartDate(v.getStartDate());
            e.setEndDate(v.getEndDate());
            e.setSpyId(v.getSpyId());
            return repo.save(e);
        }).orElseThrow(()->new RuntimeException("Mission not found: "+id));
    }
    public void delete(Integer id){ repo.deleteById(id); }
}