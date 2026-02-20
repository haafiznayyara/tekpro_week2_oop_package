/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.employee.model;

/**
 *
 * @author HAAFIZ
 */
public class Employee {
    
    private static int totalEmployee = 0;
    private static double companyBudget = 0;
    
    private int id;
    private String name;
    private Departement department;
    private EmploymentType type;
    private double salary;
    public Employee(int id, String name, Departement department,EmploymentType type, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
    }
    
    
    public static int getTotalEmployee() {
        return totalEmployee;
    }

    public static double getCompanyBudget() {
        return companyBudget;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Departement getDepartment() {
        return department;
    }
    
    public void setDepartment(Departement department) {
        this.department = department;
    }
    
    public EmploymentType getType() {
        return type;
    }
    
    public void setType(EmploymentType type) {
        this.type = type;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
