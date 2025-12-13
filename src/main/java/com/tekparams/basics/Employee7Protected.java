package com.tekparams.basics;

import com.tekparams.accessmodifiers.protectedaccessmodifier.Empolyee5Proctected;

public class Employee7Protected extends Empolyee5Proctected {
    public static void main(String[] args) {
        Employee7Protected emp = new Employee7Protected();
        emp.addEmployeeDetails(300,"Mani",75000.00);
        emp.displayEmployeeDetails();
    }
}
