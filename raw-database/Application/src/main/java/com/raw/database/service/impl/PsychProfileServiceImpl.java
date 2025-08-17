package com.raw.database.service.impl;
import com.raw.database.model.PsychProfile;
import com.raw.database.repository.PsychProfileRepository;
import com.raw.database.service.PsychProfileService;
import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;

@Service
public class PsychProfileServiceImpl implements PsychProfileService {
    private final PsychProfileRepository repo;
    public PsychProfileServiceImpl(PsychProfileRepository repo) { this.repo = repo; }
    public List<PsychProfile> getAll(){ return repo.findAll(); }
    public Optional<PsychProfile> getById(Integer id){ return repo.findById(id); }
    public PsychProfile save(PsychProfile v){ return repo.save(v); }
    public PsychProfile update(Integer id, PsychProfile v)
    {
        return repo.findById(id).map(e->{ 
            e.setSpyId(v.getSpyId());
            e.setTemperament(v.getTemperament());
            e.setStressTolerance(v.getStressTolerance());
            e.setNotes(v.getNotes());
            return repo.save(e);
        }).orElseThrow(()->new RuntimeException("PsychProfile not found: "+id));
    }
    public void delete(Integer id){ repo.deleteById(id); }
}