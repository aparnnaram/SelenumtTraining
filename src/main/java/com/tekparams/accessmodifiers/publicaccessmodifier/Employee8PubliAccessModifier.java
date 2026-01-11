package com.tekparams.accessmodifiers.publicaccessmodifier;

public class Employee8PubliAccessModifier {
    public static void main(String[] args) {
        Employee7PubliAccessModifier emp = new Employee7PubliAccessModifier();
        // Accessing public members of Employee7PubliAccessModifier class
        emp.addEmployeeDetails(107, "Grace", 120000.00);
        emp.displayEmployeeDetails();
    }
}
