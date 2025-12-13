package com.tekparams.accessmodifiers.defaultaccessmodifier;

public class Employee3Default {
    int empId;
    String empName;
    double empSalary;

    void addEmployeeDetails(int id, String name, double salary){
        empId = id;
        empName = name;
        empSalary = salary;
    }
    void displayEmployeeDetails(){
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + empSalary);
    }

    public static void main(String[] args) {
        Employee3Default emp = new Employee3Default();
        emp.addEmployeeDetails(202,"Bob",60000.75);
        emp.displayEmployeeDetails();
    }
}
