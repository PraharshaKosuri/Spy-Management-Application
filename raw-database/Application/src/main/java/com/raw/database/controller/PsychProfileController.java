package com.raw.database.controller;
import com.raw.database.model.PsychProfile;
import com.raw.database.service.PsychProfileService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Optional;

@RestController 
@RequestMapping("/PsychProfile")
public class PsychProfileController {
    private final PsychProfileService service;
    public PsychProfileController(PsychProfileService service){ this.service = service; }

    @GetMapping 
    public List<PsychProfile> getAll(){ return service.getAll(); }
    @GetMapping("/{id}") 
    public Optional<PsychProfile> getById(@PathVariable Integer id){ return service.getById(id); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public PsychProfile save(@RequestBody PsychProfile v){ return service.save(v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") 
    public PsychProfile update(@PathVariable Integer id, @RequestBody PsychProfile v){ return service.update(id, v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id){ service.delete(id); }
}