package com.raw.database.repository; 
import com.raw.database.model.Mission; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository;
 
@Repository 
public interface MissionRepository extends JpaRepository<Mission, Integer> 
{}