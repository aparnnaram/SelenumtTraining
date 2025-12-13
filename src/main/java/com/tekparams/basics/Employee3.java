package com.tekparams.basics;

import com.tekparams.accessmodifiers.prvateaccessmodifier.Employee1;

public class Employee3 {
    public static void main(String[] args) {
        Employee1 emp = new Employee1();
        // As the members of Employee1 are private, they cannot be accessed here
        // emp.addEmployeeDetails(103, "Charlie", 95000.00); //
        // emp.displayEmployeeDetails(); //
    }
}
