package com.tekparams.controlstructures;

public class WhileLoopExample {
    public static void printNumbersFrom1To10(){
        int number = 1;
        while(number <= 10){
            System.out.println(number);
            number++;
        }
    }
    public static void continueStatmentExample(){
        int number = 1;
        while(number <= 10){
            if(number==5 || number==6){
                number++;
                continue;
            }
            System.out.println(number);
            number++;
        }
    }

    public static void main(String[] args) {
        printNumbersFrom1To10();
        continueStatmentExample();
    }
}
