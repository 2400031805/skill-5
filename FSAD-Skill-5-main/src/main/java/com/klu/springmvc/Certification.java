package com.klu.springmvc;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Java Programming";
    private String dateOfCompletion = "13-03-2026";

    @Override
    public String toString() {
        return "Certification ID: " + id +
               "\nCertification Name: " + name +
               "\nDate Of Completion: " + dateOfCompletion;
    }
}