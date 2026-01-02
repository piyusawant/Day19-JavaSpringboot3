package com.example.springannotation.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("collegeStudent")
@Primary
public class CollegeStudent implements Student
{
    @Value("100")
    private int id;

    @Value("Priyanka - College")
    private String name;

    @Override
     public void display()
    {
        System.out.println("College Student ID : " + id);
        System.out.println("College Student Name : " + name);
    }
}
