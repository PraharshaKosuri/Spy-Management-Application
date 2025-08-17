package com.raw.database.repository; 
import com.raw.database.model.PsychProfile; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository; 

@Repository 
public interface PsychProfileRepository extends JpaRepository<PsychProfile, Integer> 
{}