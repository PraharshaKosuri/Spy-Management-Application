package com.raw.database.controller;
import com.raw.database.model.Mission;
import com.raw.database.service.MissionService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Optional;

@RestController 
@RequestMapping("/Mission")
public class MissionController {
    private final MissionService service;
    public MissionController(MissionService service){ this.service = service; }

    @GetMapping 
    public List<Mission> getAll(){ return service.getAll(); }
    @GetMapping("/{id}") 
    public Optional<Mission> getById(@PathVariable Integer id){ return service.getById(id); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public Mission save(@RequestBody Mission v){ return service.save(v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") 
    public Mission update(@PathVariable Integer id, @RequestBody Mission v){ return service.update(id, v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id){ service.delete(id); }
}