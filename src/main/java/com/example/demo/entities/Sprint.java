package com.example.demo.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Sprint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String description;
    private Date start_date;
    @ManyToOne
    private Project project;
}
