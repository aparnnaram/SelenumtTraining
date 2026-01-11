package com.tekparams.collectionframework.setdemo;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    LinkedHashSet<String> linkedHashSet;
    public void addElementsToLinkedHashSet(){
        linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Red");
        linkedHashSet.add("Green");
        linkedHashSet.add("Blue");
        linkedHashSet.add("Yellow");
        linkedHashSet.add(null);
        linkedHashSet.add("Purple");
        linkedHashSet.add("Green"); // Duplicate element
    }
    public void printLinkedHashSetElements(){
        System.out.println("Elements in the LinkedHashSet using Iterator:");
        Iterator<String> itr = linkedHashSet.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
    public void printLinkedHashSetElements1(){
        System.out.println("Elements in the LinkedHashSet using for-each loop:");
        for(String element : linkedHashSet){
            System.out.println(element);
        }
    }
    public void printLinkedHashSetElements2(){
        System.out.println("Elements in the LinkedHashSet using simple for loop:");
        Object[] elements = linkedHashSet.toArray();
        for(int i=0;i<elements.length;i++){
            System.out.println(elements[i]);
        }
    }
    public static void main(String[] args) {
        LinkedHashSetExample linkedHashSetExample = new LinkedHashSetExample();
        linkedHashSetExample.addElementsToLinkedHashSet();
        linkedHashSetExample.printLinkedHashSetElements();
        System.out.println();
        linkedHashSetExample.printLinkedHashSetElements1();
        System.out.println();
        linkedHashSetExample.printLinkedHashSetElements2();
    }
}
