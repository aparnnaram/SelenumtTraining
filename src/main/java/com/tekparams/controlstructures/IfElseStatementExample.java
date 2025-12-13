package com.tekparams.controlstructures;

public class IfElseStatementExample {

    public static void biggestOfTwoNumbers(int num1,int num2){
        //Check if num1 is greater than num2
        if (num1 > num2) {
            System.out.println(num1 + " is the biggest number");
        } else{
            System.out.println(num2 + " is the biggest number");
        }
    }
    public static void main(String[] args) {
        IfElseStatementExample.biggestOfTwoNumbers(500,400);
   }
}
