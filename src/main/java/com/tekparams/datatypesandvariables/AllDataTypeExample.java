package com.tekparams.datatypesandvariables;

import java.time.LocalDate;

public class AllDataTypeExample {
    public static void main(String[] args) {
        byte age = 50;
        System.out.println(age);
        short amount = 5000;
        System.out.println(amount);
        int distance = 6000;
        System.out.println((distance));
        long population = 700000;
        System.out.println(population);
        float price = 4500.60f;
        System.out.println(price);
        double weight = 65.50;
        System.out.println(weight);
        char grade = 'A';
        System.out.println(grade);
        boolean isAvailable = true;
        System.out.println(isAvailable);
        // Non-primitive
        String name = "Tekparams";
        System.out.println(name);
        int[] marks = {80,90,95};
        String[] listCfCities = {"Chennail","Bangalore","Hyderabad"};
        for (String city : listCfCities) {
            System.out.println(city);
        }
        LocalDate currentDate = LocalDate.of(2025,10,10);
        System.out.println(currentDate.toString());;
    }
}
