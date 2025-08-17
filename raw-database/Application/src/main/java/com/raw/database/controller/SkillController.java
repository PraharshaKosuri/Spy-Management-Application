package com.raw.database.controller;
import com.raw.database.model.Skill;
import com.raw.database.service.SkillService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Optional;

@RestController 
@RequestMapping("/Skill")
public class SkillController {
    private final SkillService service;
    public SkillController(SkillService service){ this.service = service; }

    @GetMapping 
    public List<Skill> getAll(){ return service.getAll(); }
    @GetMapping("/{id}") 
    public Optional<Skill> getById(@PathVariable Integer id){ return service.getById(id); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public Skill save(@RequestBody Skill v){ return service.save(v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") 
    public Skill update(@PathVariable Integer id, @RequestBody Skill v){ return service.update(id, v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id){ service.delete(id); }
}