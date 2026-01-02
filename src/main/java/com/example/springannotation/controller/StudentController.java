package com.example.springannotation.controller;

import com.example.springannotation.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController
{
    //Uses @Primary Automatically
    @Autowired
    private Student student;

    //Explicitly Choose Bean
    @Autowired
    @Qualifier("schoolStudent")
    private Student schoolStudent;

    public void execute()
    {
        System.out.println("***** Primary Student ****");
        student.display();

        System.out.println("***** Qualified Student ****");
        schoolStudent.display();
    }
}
