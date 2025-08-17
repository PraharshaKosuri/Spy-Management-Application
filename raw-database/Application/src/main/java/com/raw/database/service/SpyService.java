package com.raw.database.service;
import com.raw.database.model.Spy;
import java.util.List; import java.util.Optional;
public interface SpyService {
    List<Spy> getAll();
    Optional<Spy> getById(Integer id);
    Spy save(Spy v);
    Spy update(Integer id, Spy v);
    void delete(Integer id);
}