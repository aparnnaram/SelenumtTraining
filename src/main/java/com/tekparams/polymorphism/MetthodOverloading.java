package com.tekparams.polymorphism;

import java.util.Scanner;

public class MetthodOverloading {

    public int addNumbers(int num1, int num2){
        int sum = num1+num2;
        System.out.println("The sum of two numbers is "+sum);
        return sum;
    }

    public int addNumbers(int num1, int num2, int num3){
        int sum = num1+num2+num3;
        System.out.println("The sum of given numbers is "+sum);
        return sum;
    }

    public static void main(String[] args) {
        MetthodOverloading mo = new MetthodOverloading();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers to add:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int sum =mo.addNumbers(a,b);
        int sum2 =mo.addNumbers(a,b,c);
    }
}
