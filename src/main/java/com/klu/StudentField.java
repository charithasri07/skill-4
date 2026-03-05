package com.klu;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentField {

    @Value("30634")
    private int studentId;

    @Value("karthik")
    private String name;

    @Value("ECE")
    private String course;

    @Value("5")
    private int year;

    public void display() {
        System.out.println("Field Injection:");
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}