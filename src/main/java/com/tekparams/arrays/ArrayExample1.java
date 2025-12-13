package com.tekparams.arrays;

import java.util.Scanner;

public class ArrayExample1 {
    static int number;
    static int[] arr;
    static Scanner sc = new Scanner(System.in);;

    public static void initializeArray(){
        number = 10;
        arr = new int[number];
        System.out.println("Enter " + number + " integers:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void printArraValues(){
        for(int i : arr){
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        initializeArray();
        printArraValues();
        sc.close();
    }
}
