package com.raw.database.model;

import jakarta.persistence.*;

@Entity
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer spyId;
    private String name;
    private int level;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getSpyId() { return spyId; }
    public void setSpyId(Integer spyId) { this.spyId = spyId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
}
