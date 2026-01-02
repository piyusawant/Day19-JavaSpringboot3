package com.example.springannotation;

import com.example.springannotation.config.AppConfig;
import com.example.springannotation.controller.StudentController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentController controller = context.getBean(StudentController.class);
        controller.execute();

        context.close();
    }
}
