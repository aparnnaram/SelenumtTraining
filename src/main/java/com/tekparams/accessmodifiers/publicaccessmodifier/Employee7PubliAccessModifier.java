package com.tekparams.accessmodifiers.publicaccessmodifier;

public class Employee7PubliAccessModifier {
    public int empId;
    public String empName;
    public double empSalary;

    public void addEmployeeDetails(int id, String name, double salary){
        empId = id;
        empName = name;
        empSalary = salary;
    }
    public void displayEmployeeDetails(){
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + empSalary);
    }

    public static void main(String[] args) {
        Employee7PubliAccessModifier emp = new Employee7PubliAccessModifier();
        emp.addEmployeeDetails(500,"Ajay",70000.00);
        emp.displayEmployeeDetails();

    }
}
