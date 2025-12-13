package com.tekparams.accessmodifiers.prvateaccessmodifier;

public class Employee2 {
    public static void main(String[] args) {
        Employee1 emp = new Employee1();
        // As the members of Employee1 are private, they cannot be accessed here
        // emp.addEmployeeDetails(102, "Bob", 85000.00); //
        // emp.displayEmployeeDetails(); //
    }
}
