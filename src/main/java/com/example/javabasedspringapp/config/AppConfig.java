package com.example.javabasedspringapp.config;

import com.example.javabasedspringapp.model.Department;
import com.example.javabasedspringapp.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig
{
    @Bean
    public Department department()
    {
        return new Department("IT DepartMent");
    }

    @Bean
    public Employee employee()
    {
        return new Employee(100, "Priyanka", department());
    }


}
//Spring creates only one department object(Singleton)