package com.sherbrookeuniversity.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double garde;
    private String tel;
    private String speciality;
    private String birthday;
    private String adress;
    private double departement;
}
