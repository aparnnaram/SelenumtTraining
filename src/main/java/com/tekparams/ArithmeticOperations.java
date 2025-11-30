package com.tekparams;

public class ArithmeticOperations {
    //Addition method
    //To add two numbers and print the result
    public void addition(){
        int a=1000;
        int b=2000;
        int c=0;
        c = a + b;
        System.out.println(c);
    }
    public void addition1(){
        int a = 10;
        int b = 10;
        int result = a + b;
        System.out.println(result);
    }
    public void multiplication(){
        int a=1-50;
        int b=40;
        int result = a * b;
        System.out.println(result);
    }
    public void subtraction()
    {
        int a = 500,b=300,c;
        c= a-b;
        System.out.println("Subtraction result is : " + c);
    }
    public void division(){
        int a= 500 , b=50 ,c;
        c=a/b;
        System.out.println("Division result is "+ c);
    }
    public static void main(String[] args) {
        ArithmeticOperations arithmeticOperations = new ArithmeticOperations();
        arithmeticOperations.addition();
        arithmeticOperations.subtraction();
    }
}
