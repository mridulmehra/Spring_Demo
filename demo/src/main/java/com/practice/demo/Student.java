package com.practice.demo;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "student_name", unique=false, nullable=false, length=50)
    private String studentName;

    @Column




}
