package com.raw.database.service.impl;
import com.raw.database.model.Spy;
import com.raw.database.repository.SpyRepository;
import com.raw.database.service.SpyService;
import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;

@Service
public class SpyServiceImpl implements SpyService {
    private final SpyRepository repo;
    public SpyServiceImpl(SpyRepository repo) { this.repo = repo; }
    public List<Spy> getAll(){ return repo.findAll(); }
    public Optional<Spy> getById(Integer id){ return repo.findById(id); }
    public Spy save(Spy v){ return repo.save(v); }
    public Spy update(Integer id, Spy v)
    {
        return repo.findById(id).map(e->{ 
            e.setCodeName(v.getCodeName());
            e.setRealName(v.getRealName());
            e.setNationality(v.getNationality());
            e.setClearanceLevel(v.getClearanceLevel());
            e.setSpecialty(v.getSpecialty());
            e.setStatus(v.getStatus());
            return repo.save(e);
        }).orElseThrow(()->new RuntimeException("Spy not found: "+id));
    }
    public void delete(Integer id){ repo.deleteById(id); }
}