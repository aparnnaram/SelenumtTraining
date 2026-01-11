package com.tekparams.collectionframework.listdemo;

import java.util.ArrayList;

public class ArrayListExample {
    ArrayList arrayList = new ArrayList();

    public void addElementsToArrayList(){
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Orange");
        arrayList.add("Grapes");
        arrayList.add("Mango");
        arrayList.add("Orange"); // Duplicate element
    }
    public void printArrayListElements(){
        System.out.println("Elements in the ArrayList:");
        for(Object element : arrayList){
            System.out.println(element);
        }
    }

    public void printArrayListElements1(){
        // Print array list element using iterator method
        System.out.println("Elements in the ArrayList using iterator:");
        java.util.Iterator iterator = arrayList.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }

    public static void main(String[] args) {
        ArrayListExample arrayListExample = new ArrayListExample();
        arrayListExample.addElementsToArrayList();
        arrayListExample.printArrayListElements();
        arrayListExample.printArrayListElements1();
    }
}
