package com.tekparams.collectionframework.setdemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {
    HashSet<String> hashSet;
    public void addElementsToHashSet() {
        // Implementation for adding elements to HashSet
        hashSet = new HashSet<>();
        hashSet.add("Red");
        hashSet.add("Green");
        hashSet.add("Blue");
        hashSet.add(null);
        hashSet.add("Yellow");
        hashSet.add("Green"); // Duplicate element
    }
    public void printHashSetElements() {
        // Implementation for printing elements of HashSet
        Iterator<String> iterator = hashSet.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
    public void printHashSetElements1() {
        // Implementation for printing elements of HashSet using for-each loop
        for(String color : hashSet){
            System.out.println(color);
        }
    }
    public void printHashSetElements2() {
        // Implementation for printing elements of HashSet using lambda expression
        for(int i=0; i<hashSet.size(); i++){
            System.out.println(hashSet.toArray()[i]);
        }
    }

    public static void main(String[] args) {
        HashSetExample hashSetExample = new HashSetExample();
        hashSetExample.addElementsToHashSet();
        System.out.println("Printing HashSet elements using iterator:");
        hashSetExample.printHashSetElements();
        System.out.println("\nPrinting HashSet elements using for-each loop:");
        hashSetExample.printHashSetElements1();
        System.out.println("\nPrinting HashSet elements using array conversion:");
        hashSetExample.printHashSetElements2();
    }
}
