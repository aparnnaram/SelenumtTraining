package com.tekparams.dateexamples;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;



public class DateExample1 {
    LocalDate date = LocalDate.now();
    LocalTime time = LocalTime.now();
    LocalDateTime dateTime = LocalDateTime.now();
    LocalDate dob = LocalDate.of(1995, 5, 23);

    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public void printTodayDate(){
        System.out.println("Today's date with default format:"+ date);
        System.out.println("Today's date is: " + date.format(dateFormatter));
    }
    public void printCurrentTime(){
        System.out.println("Current time with default format:"+ time);
        System.out.println("Current time is: " + time.format(timeFormatter));
    }
    public void printCurrentDateTime(){
        System.out.println("Current date and time with default format:"+ dateTime);
        System.out.println("Current date and time is: " + dateTime.format(dateTimeFormatter));
    }
    public void printDOB(){
        System.out.println("Date of Birth with default format:"+ dob);
        System.out.println("Date of Birth is: " + dob.format(dateFormatter));
    }

    public static void main(String[] args) {
        DateExample1 dateExample1 = new DateExample1();
        dateExample1.printTodayDate();
        dateExample1.printCurrentTime();
        dateExample1.printCurrentDateTime();
        dateExample1.printDOB();
    }
}
