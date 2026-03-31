package com.klu.springmvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "NagaLakshmi";
    private String gender = "Female";

    @Autowired
    private Certification certification;

    public String display() {
        return "Student ID: " + id +
               "\nName: " + name +
               "\nGender: " + gender +
               "\n" + certification;
    }
}