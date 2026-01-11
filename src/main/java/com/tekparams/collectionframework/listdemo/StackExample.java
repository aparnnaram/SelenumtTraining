package com.tekparams.collectionframework.listdemo;

import java.util.Iterator;
import java.util.Stack;

public class StackExample {
    // Create an object of Stack
    Stack<String> stack = new Stack<>();

    public void addElementsToStack(){
        // Adding elements to the Stack
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        stack.push("Date");
        stack.push("Elderberry");
        stack.push("Fig");
        System.out.println("Elements added to stack: " + stack);
    }
    public void printStackElements(){
        System.out.println("Current stack elements: " + stack);
        Iterator iterator = stack.iterator();
        System.out.println("Iterating through stack elements:");
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
    public void removeElementsFromStack(){
        // Removing elements from the Stack
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Stack after popping two elements: " + stack);
    }
    public static void main(String[] args) {
        StackExample stackExample = new StackExample();
        stackExample.addElementsToStack();
        System.out.println("");
        stackExample.printStackElements();
        System.out.println("");
        stackExample.removeElementsFromStack();
        System.out.println("");
        stackExample.printStackElements();
    }
}
