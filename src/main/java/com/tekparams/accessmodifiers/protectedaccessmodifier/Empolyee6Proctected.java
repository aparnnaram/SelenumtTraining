package com.tekparams.accessmodifiers.protectedaccessmodifier;

public class Empolyee6Proctected {
    public static void main(String[] args) {
        Empolyee5Proctected emp = new Empolyee5Proctected();
        // Accessing protected members of Empolyee5Proctected class
        emp.addEmployeeDetails(106, "Frank", 115000.00);
        emp.displayEmployeeDetails();
    }
}
