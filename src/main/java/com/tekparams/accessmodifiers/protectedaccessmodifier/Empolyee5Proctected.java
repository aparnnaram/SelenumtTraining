package com.tekparams.accessmodifiers.protectedaccessmodifier;

public class Empolyee5Proctected {
    protected int empId;
    protected String empName;
    protected double empSalary;

    protected void addEmployeeDetails(int id, String name, double salary){
        empId = id;
        empName = name;
        empSalary = salary;
    }
    protected void displayEmployeeDetails(){
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + empSalary);
    }

    public static void main(String[] args) {
        Empolyee5Proctected emp = new Empolyee5Proctected();
        emp.empSalary=60000.00;
        emp.addEmployeeDetails(200,"Ravi",60000.00);
        emp.displayEmployeeDetails();
    }

}
