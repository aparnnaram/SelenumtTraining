package com.tekparams.controlstructures;

public class DoWhileLoopExample {
    public static void printNumbersFrom1To10(){
        int number = 1;
        do{
            System.out.println(number);
            number++;
        }while(number<=10);
    }

    public static void main(String[] args) {
        printNumbersFrom1To10();
    }
}
