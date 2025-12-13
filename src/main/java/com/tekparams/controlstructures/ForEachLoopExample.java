package com.tekparams.controlstructures;

public class ForEachLoopExample {
    public static void printArrayValues(){
        int[] arr = {10,20,30,40,50,60,70,80,90,100};
        for(int value : arr){
            System.out.println(value);
        }
    }

    public static void main(String[] args) {
        printArrayValues();
    }
}
