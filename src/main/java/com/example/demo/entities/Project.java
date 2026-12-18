package com.example.demo.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private String description;
    @ManyToMany(mappedBy = "projects")
    private List<User> users;
    @OneToMany(mappedBy = "project")
    private List<Sprint> sprints;
}
