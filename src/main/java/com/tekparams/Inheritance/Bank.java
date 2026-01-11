package com.tekparams.Inheritance;

public class Bank {
    // Inheritance Example
    protected String bankCode;
    protected String bankName;
    protected String branchName;

    protected Bank(){
        bankCode = "001";
        bankName = "HDFC Bank";
        branchName = "Bangalore";
    }

    public void displayBankDetails(){
        System.out.println("Bank Code: " + bankCode);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Branch Name: " + branchName);
    }
}
