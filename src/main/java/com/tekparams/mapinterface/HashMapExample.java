package com.tekparams.mapinterface;

import java.util.HashMap;

public class HashMapExample {
    HashMap<Integer,String> hashMap = new HashMap<>();
    public void addElementsToHashMap(){
        hashMap.put(1,"Apple");
        hashMap.put(2,"Banana");
        hashMap.put(3,"Orange");
        hashMap.put(4,"Grapes");
        hashMap.put(5,"Mango");
        System.out.println("Elements in the HashMap: "+hashMap);
    }
    public void printHashMapElements(){
        System.out.println("Elements in the HashMap are: ");
        for(Integer key : hashMap.keySet()){
            System.out.println("Key: "+key + ", Value: "+hashMap.get(key));
        }
    }

    public static void main(String[] args) {
        HashMapExample hashMapExample = new HashMapExample();
        hashMapExample.addElementsToHashMap();
        hashMapExample.printHashMapElements();
    }
}
