package com.tekparams.Inheritance;

public class SavingsAccount extends Bank {
    String savingsAccountNumber;
    double savingsBalance;

    public SavingsAccount(String savingsAccountNumber, double savingsBalance) {
        this.savingsAccountNumber = savingsAccountNumber;
        this.savingsBalance = savingsBalance;
    }

    public void displayAccountDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Bank Branch: " + branchName);
        System.out.println("Savings Account Number: " + savingsAccountNumber);
        System.out.println("Savings Balance: " + savingsBalance);
    }

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("4766767635664", 5000.00);
//        sa.displayBankDetails();
        sa.displayAccountDetails();
    }
}
