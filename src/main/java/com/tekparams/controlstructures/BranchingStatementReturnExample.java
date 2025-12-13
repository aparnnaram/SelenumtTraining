package com.tekparams.controlstructures;

public class BranchingStatementReturnExample {
    public static int addTwoNumbers(int a, int b){
        int c = a + b;
        return c;
    }

    public static void main(String[] args) {
        int sum = addTwoNumbers(500,300);
        System.out.println("The sum of two number is "+sum);
    }
}

