package com.tekparams.oops;

public class Employee {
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
        Employee emp = new Employee();
        emp.addEmployeeDetails(365,"Raja",50000.50);
        emp.displayEmployeeDetails();
    }
}
