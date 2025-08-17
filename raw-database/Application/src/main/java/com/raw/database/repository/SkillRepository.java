package com.raw.database.repository; 
import com.raw.database.model.Skill; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository;
 
@Repository 
public interface SkillRepository extends JpaRepository<Skill, Integer> 
{}