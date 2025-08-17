package com.raw.database.controller;
import com.raw.database.model.Spy;
import com.raw.database.service.SpyService;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Optional;

@RestController 
@RequestMapping("/Spy")
public class SpyController {
    private final SpyService service;
    public SpyController(SpyService service){ this.service = service; }

    @GetMapping 
    public List<Spy> getAll(){ return service.getAll(); }
    @GetMapping("/{id}") 
    public Optional<Spy> getById(@PathVariable Integer id){ return service.getById(id); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PostMapping 
    public Spy save(@RequestBody Spy v){ return service.save(v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}") 
    public Spy update(@PathVariable Integer id, @RequestBody Spy v){ return service.update(id, v); }
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id){ service.delete(id); }
}