package com.example.javabasedspringapp.model;

public class Employee
{
    private int id;
    private String name;
    private Department department;

    public Employee(int id, String name, Department department)
    {
        this.id = id;
        this.name = name;
        this.department = department;
    }
    public void showDetails()
    {
        System.out.println("Employee ID : " + id);
        System.out.println("Employee Name : " + name);
        System.out.println("Department : " + department.getDeptName());
        System.out.println("Department Object HashCode: " + department.hashCode());
    }
}
