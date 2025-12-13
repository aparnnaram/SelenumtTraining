package com.tekparams.controlstructures;

public class IfElseIfLadderExample {
    public static void findTheDayOfWeek(int day){
        if(day==1){
            System.out.println("sunday");
        }else if(day==2){
            System.out.println("Monday");
        }else if(day==3){
            System.out.println("Tuesday");
        }else if(day==4){
            System.out.println("Wednesday");
        }else if(day==5){
            System.out.println("Thursday");
        }else if(day==6){
            System.out.println("Friday");
        }else{
            System.out.println("Saturday");
        }
    }

    public static void main(String[] args) {
        IfElseIfLadderExample.findTheDayOfWeek(7);
    }
}
