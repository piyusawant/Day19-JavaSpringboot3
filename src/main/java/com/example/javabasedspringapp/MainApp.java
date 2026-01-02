package com.example.javabasedspringapp;

import com.example.javabasedspringapp.config.AppConfig;
import com.example.javabasedspringapp.model.Employee;
import com.example.javabasedspringapp.model.Department;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class MainApp
{
    public static void main(String[] args)
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Employee emp1 = context.getBean(Employee.class);
        Employee emp2 = context.getBean(Employee.class);

        Department dept1 = context.getBean(Department.class);
        Department dept2 = context.getBean(Department.class);

        emp1.showDetails();
      //  emp2.showDetails();// point to single object reference

        System.out.println("\nEmployee Object Same ? : " + (emp1 == emp2));
        System.out.println("Department Object Same ? : " + (dept1 == dept2));

        context.close();
    }
}
//getBean() method returns same object when scope is singletone
// so emp1 and 2 objects same result