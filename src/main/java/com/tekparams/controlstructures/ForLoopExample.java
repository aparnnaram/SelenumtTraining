package com.tekparams.controlstructures;

public class ForLoopExample {
    static int[] arr = {10,20,30,40,50,60,70,80,90,100};
    public static void printArrayValues(){
        for(int i=0;i<10;i++){
            System.out.println(arr[i]);
        }
    }
    public static void breakStatmentExample(){
        for(int i=1;i<=10;i++){
            if(i==5){
                System.out.println("Breaking the value at i=5");
                break;
            }
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        printArrayValues();
        breakStatmentExample();
    }
}
