package com.tekparams.accessmodifiers.defaultaccessmodifier;

public class Employee4Default {
    public static void main(String[] args) {
        Employee3Default emp = new Employee3Default();
        // Accessing default members of Employee3Default class
        emp.addEmployeeDetails(104, "David", 105000.00);
        emp.displayEmployeeDetails();
    }
}
