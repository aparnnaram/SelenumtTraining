package com.tekparams.collectionframework.queuedemo;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExample {
    PriorityQueue<Integer> queue = new PriorityQueue<>();
    public void addElementsToQueue(){
        queue.add(25);
        queue.add(15);
        queue.add(30);
        queue.add(10);
        queue.add(5);
        System.out.println("Elements in the Priority Queue: "+queue);
    }
    public void removeElementsFromQueue(){
        queue.remove();
        System.out.println("Elements in the Priority Queue after removing the head element: "+queue);
    }
    public void printQueueElements(){
        System.out.println("Elements in the Priority Queue are: ");
        for(Integer element : queue){
            System.out.println(element);
        }
    }
    public static void main(String[] args) {
        QueueExample queueExample = new QueueExample();
        queueExample.addElementsToQueue();
        queueExample.removeElementsFromQueue();
        queueExample.printQueueElements();
    }
}
