package com.tekparams;

public class ArithmeticOperations {
    // Addition Method
    // This method adds two numbers.
    public void addition(){
        int a=100;
        int b=200;
        int c=0;
        c = a + b;
        System.out.println(c);
    }
    public static void main(String[] args) {
        ArithmeticOperations arithmeticOperations = new ArithmeticOperations();
        arithmeticOperations.addition();
    }
}
