package com.raw.database.controller;
import com.raw.database.model.PhysicalStats;
import com.raw.database.service.PhysicalStatsService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Optional;

@RestController 
@RequestMapping("/PhysicalStats")
public class PhysicalStatsController {
    private final PhysicalStatsService service;
    public PhysicalStatsController(PhysicalStatsService service){ this.service = service; }

    @GetMapping 
    public List<PhysicalStats> getAll(){ return service.getAll(); }
    @GetMapping("/{id}") 
    public Optional<PhysicalStats> getById(@PathVariable Integer id){ return service.getById(id); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public PhysicalStats save(@RequestBody PhysicalStats v){ return service.save(v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") 
    public PhysicalStats update(@PathVariable Integer id, @RequestBody PhysicalStats v){ return service.update(id, v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id){ service.delete(id); }
}