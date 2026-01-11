package com.tekparams.basics;

import com.tekparams.accessmodifiers.publicaccessmodifier.Employee7PubliAccessModifier;

public class Employee9PubliAccessModifier {
    public static void main(String[] args) {
        Employee7PubliAccessModifier emp = new Employee7PubliAccessModifier();
        emp.addEmployeeDetails(108, "Hank", 125000.00);
        emp.displayEmployeeDetails();
    }
}
