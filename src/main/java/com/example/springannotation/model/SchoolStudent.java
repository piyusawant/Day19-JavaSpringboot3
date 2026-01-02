package com.example.springannotation.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("schoolStudent")
public class SchoolStudent implements Student
{
    @Value("200")
    private int id;

    @Value("Rohan - School")
    private String name;

    @Override
    public void display()
    {
        System.out.println("School Student ID : " + id);
        System.out.println("School Student Name : " + name);
    }
}
