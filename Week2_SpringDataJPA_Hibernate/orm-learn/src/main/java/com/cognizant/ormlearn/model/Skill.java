package com.cognizant.ormlearn.model;

import jakarta.persistence.*;

@Entity
@Table(name = "skill")
public class Skill {
    @Id @GeneratedValue @Column(name = "sk_id") private Integer id;
    @Column(name = "sk_name") private String name;
    public Skill() {}
    public Skill(String name) { this.name = name; }
    public Integer getId() { return id; }
    public String getName() { return name; }
}
