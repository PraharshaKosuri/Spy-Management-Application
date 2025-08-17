package com.raw.database.service.impl;
import com.raw.database.model.Skill;
import com.raw.database.repository.SkillRepository;
import com.raw.database.service.SkillService;
import org.springframework.stereotype.Service;
import java.util.List; import java.util.Optional;

@Service
public class SkillServiceImpl implements SkillService {
    private final SkillRepository repo;
    public SkillServiceImpl(SkillRepository repo) { this.repo = repo; }
    public List<Skill> getAll(){ return repo.findAll(); }
    public Optional<Skill> getById(Integer id){ return repo.findById(id); }
    public Skill save(Skill v){ return repo.save(v); }
    public Skill update(Integer id, Skill v)
    {
        return repo.findById(id).map(e->{ 
            e.setSpyId(v.getSpyId());
            e.setName(v.getName());
            e.setLevel(v.getLevel());
            return repo.save(e);
        }).orElseThrow(()->new RuntimeException("Skill not found: "+id));
    }
    public void delete(Integer id){ repo.deleteById(id); }
}