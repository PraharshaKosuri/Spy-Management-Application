package com.raw.database.repository; 
import com.raw.database.model.PhysicalStats; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository; 

@Repository 
public interface PhysicalStatsRepository extends JpaRepository<PhysicalStats, Integer> 
{}