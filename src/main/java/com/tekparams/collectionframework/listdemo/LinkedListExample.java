package com.tekparams.collectionframework.listdemo;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListExample {
    LinkedList linkedList = new LinkedList();

    public void addElementsToLinkedList(){
        linkedList.add("Apple");
        linkedList.add("Banana");
        linkedList.add("Cherry");
        linkedList.add("Date");
        linkedList.add("Elderberry");
        linkedList.add("Cherry");
    }
    public void printLinkedListElements(){
        System.out.println("Elements in the LinkedList:");
        for(Object element : linkedList){
            System.out.println(element);
        }
    }
    public void printLinkedListElements1(){
        System.out.println("Elements in the LinkedList using forEach:");
        Iterator itr = linkedList.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
    public void removeElementFromLinkedList(String element){
        linkedList.remove(element);
        System.out.println(element + " has been removed from the LinkedList.");
    }
    public static void main(String[] args) {
        LinkedListExample llExample = new LinkedListExample();
        llExample.addElementsToLinkedList();
        System.out.println();
        llExample.printLinkedListElements();
        System.out.println();
        llExample.printLinkedListElements1();
        System.out.println();
        llExample.removeElementFromLinkedList("Cherry");
        System.out.println();
        llExample.printLinkedListElements();
    }
}
