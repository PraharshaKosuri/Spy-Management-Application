package com.raw.database.repository; 
import com.raw.database.model.Spy; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository; 

@Repository 
public interface SpyRepository extends JpaRepository<Spy, Integer> 
{}