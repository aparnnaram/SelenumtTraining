package com.tekparams.collectionframework.listdemo;

import java.util.Iterator;
import java.util.Vector;

public class VectorExample {
    Vector<String> vector = new Vector();

    public void addElementsToVector(){
        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");
        vector.add("Date");
        vector.add("Elderberry");
        vector.add("Fig");
        vector.add("Grape");
    }
    public void printVectorElements(){
        System.out.println("Elements in the Vector:");
        for(Object element : vector){
            System.out.println(element);
        }
    }
    public void printVectorElements1(){
        System.out.println("Elements in the Vector using for loop:");
        for(int i=0;i<vector.size();i++){
            System.out.println(vector.get(i));
        }
    }
    public void printVectorElements2(){
        System.out.println("Elements in the Vector using while loop:");
        Iterator itr = vector.iterator();
        while (itr.hasNext()){
            System.out.println(itr.next());
        }
    }
    public static void main(String[] args) {
        VectorExample vectorExample = new VectorExample();
        vectorExample.addElementsToVector();
        vectorExample.printVectorElements();
        vectorExample.printVectorElements1();
        vectorExample.printVectorElements2();
    }
}
