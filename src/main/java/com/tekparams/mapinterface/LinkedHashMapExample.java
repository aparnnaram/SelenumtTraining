package com.tekparams.mapinterface;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    LinkedHashMap<String,String> linkedHashMap = new LinkedHashMap<>();
    public void addElementsToLinkedHashMap(){
        linkedHashMap.put("UAT","https://uat.example.com");
        linkedHashMap.put("DEV","https://dev.example.com");
        linkedHashMap.put("PROD","https://prod.example.com");
        linkedHashMap.put("QA","https://qa.example.com");
        System.out.println("Elements in the LinkedHashMap: "+linkedHashMap);
    }
    public void printLinkedHashMapElements(){
        System.out.println("Elements in the LinkedHashMap:");
        for(String key : linkedHashMap.keySet()){
            System.out.println("Key: " + key + ", Value: " + linkedHashMap.get(key));
        }
    }
    // print LinkedHashMap elements using iterator() method
    public void printLinkedHashMapElements1(){
        System.out.println("Elements in the LinkedHashMap using iterator:");
        java.util.Iterator<String> iterator = linkedHashMap.keySet().iterator();
        while(iterator.hasNext()){
            String key = iterator.next();
            System.out.println("Key: " + key + ", Value: " + linkedHashMap.get(key));
        }
    }
    // print LinkedHashMap elements using simple for loop
    public void printLinkedHashMapElements2(){
        System.out.println("Elements in the LinkedHashMap using for loop:");
        Object[] keys = linkedHashMap.keySet().toArray();
        for(int i=0;i<keys.length;i++){
            String key = (String) keys[i];
            System.out.println("Key: " + key + ", Value: " + linkedHashMap.get(key));
        }
    }
    // Write a method to explore entrySet() method of LinkedHashMap
    public void printLinkedHashMapUsingEntrySet(){
        System.out.println("Elements in the LinkedHashMap using entrySet:");
        // Write below code seto by steo
        for(Map.Entry<String,String> entry : linkedHashMap.entrySet()){
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        LinkedHashMapExample linkedHashMapExample = new LinkedHashMapExample();
        linkedHashMapExample.addElementsToLinkedHashMap();
        linkedHashMapExample.printLinkedHashMapElements();
        System.out.println();
        linkedHashMapExample.printLinkedHashMapElements1();
        System.out.println();
        linkedHashMapExample.printLinkedHashMapElements2();
        System.out.println();
        linkedHashMapExample.printLinkedHashMapUsingEntrySet();
    }
}
