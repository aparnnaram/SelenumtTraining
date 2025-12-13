package com.tekparams.accessmodifiers.prvateaccessmodifier;

public class Employee1 {
    private int empId;
    private String empName;
    private double empSalary;

    private void addEmployeeDetails(int id, String name, double salary){
        empId = id;
        empName = name;
        empSalary = salary;
    }
    private void displayEmployeeDetails(){
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + empSalary);
    }

    public static void main(String[] args) {
        Employee1 emp = new Employee1();
        emp.addEmployeeDetails(101,"Alice",75000.00);
        emp.displayEmployeeDetails();
    }

}
