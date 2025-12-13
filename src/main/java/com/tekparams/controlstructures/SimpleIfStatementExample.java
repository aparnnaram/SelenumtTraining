package com.tekparams.controlstructures;

public class SimpleIfStatementExample {
    public static void checkNuberIsPositive(int number){
        //Check if the number is positive
        if (number > 0) {
            System.out.println("The number is positive ");
        }
    }
    public static void main(String[] args) {
        SimpleIfStatementExample.checkNuberIsPositive(40);
    }
}
