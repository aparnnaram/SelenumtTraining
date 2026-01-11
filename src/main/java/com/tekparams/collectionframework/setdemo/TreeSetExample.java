package com.tekparams.collectionframework.setdemo;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetExample {
    TreeSet<String> treeSet = new TreeSet<>();
    public void addElementsToTreeSet(){
        treeSet.add("Orange");
        treeSet.add("Apple");
        treeSet.add("Banana");
        treeSet.add("Grapes");
        treeSet.add("Pineapple");
        treeSet.add("Apple"); // Duplicate element
    }
    public void printTreeSetElements(){
        System.out.println("Elements in the TreeSet (sorted order):");
        for(String element : treeSet){
            System.out.println(element);
        }
    }
    public void printTreeSetElements1(){
        System.out.println("Elements in the TreeSet using iterator: ");
        Iterator<String> itr = treeSet.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
    public static void main(String[] args) {
        TreeSetExample treeSetExample = new TreeSetExample();
        treeSetExample.addElementsToTreeSet();
        treeSetExample.printTreeSetElements();
        System.out.println();
        treeSetExample.printTreeSetElements1();
    }
}
