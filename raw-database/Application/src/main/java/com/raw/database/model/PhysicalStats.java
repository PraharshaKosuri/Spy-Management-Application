package com.raw.database.model;

import jakarta.persistence.*;

@Entity
public class PhysicalStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer spyId;
    private int heightCm;
    private int weightKg;
    private String fitnessGrade; 

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getSpyId() { return spyId; }
    public void setSpyId(Integer spyId) { this.spyId = spyId; }
    public int getHeightCm() { return heightCm; }
    public void setHeightCm(int heightCm) { this.heightCm = heightCm; }
    public int getWeightKg() { return weightKg; }
    public void setWeightKg(int weightKg) { this.weightKg = weightKg; }
    public String getFitnessGrade() { return fitnessGrade; }
    public void setFitnessGrade(String fitnessGrade) { this.fitnessGrade = fitnessGrade; }
}
