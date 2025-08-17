package com.raw.database.model;

import jakarta.persistence.*;

@Entity
public class PsychProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer spyId;
    private String temperament; 
    private String stressTolerance; 
    private String notes;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getSpyId() { return spyId; }
    public void setSpyId(Integer spyId) { this.spyId = spyId; }
    public String getTemperament() { return temperament; }
    public void setTemperament(String temperament) { this.temperament = temperament; }
    public String getStressTolerance() { return stressTolerance; }
    public void setStressTolerance(String stressTolerance) { this.stressTolerance = stressTolerance; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
