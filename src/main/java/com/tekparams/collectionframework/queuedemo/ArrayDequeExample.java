package com.tekparams.collectionframework.queuedemo;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/**
 * Simple examples demonstrating ArrayDeque usage as a queue (FIFO), a stack (LIFO),
 * and general iteration. Placed under com.tekparams.collectionframework.queuedemo.
 */
public class ArrayDequeExample {
    private final Deque<Integer> deque = new ArrayDeque<>();

    /** Add elements to the deque using common methods. */
    public void addElements() {
        System.out.println("=== addElements() ===");
        System.out.println("Adding elements using add()/addLast()/offerLast()");
        deque.add(10);          // equivalent to addLast
        deque.addLast(20);
        deque.offerLast(30);    // offerLast returns boolean; prefer when capacity-constrained
        System.out.println("Deque contents: " + deque);
    }

    /** Demonstrate FIFO (queue) behavior. */
    public void fifoExample() {
        System.out.println("\n=== fifoExample() - FIFO (queue semantics) ===");
        System.out.println("Initial deque: " + deque);

        // poll() retrieves and removes head, or returns null if empty
        Integer head = deque.poll();
        System.out.println("polled head: " + head + " -> deque: " + deque);

        // remove() retrieves and removes head, but throws exception if empty
        head = deque.remove();
        System.out.println("removed head: " + head + " -> deque: " + deque);

        // peek() retrieves head without removing
        Integer peeked = deque.peek();
        System.out.println("peeked head (no remove): " + peeked + " -> deque: " + deque);
    }

    /** Demonstrate LIFO (stack) behavior. */
    public void lifoExample() {
        System.out.println("\n=== lifoExample() - LIFO (stack semantics) ===");
        deque.clear();

        // push() pushes onto head (same as addFirst)
        deque.push(100);
        deque.push(200);
        deque.push(300);
        System.out.println("After pushes (top is first): " + deque);

        // pop() pops from head
        Integer top = deque.pop();
        System.out.println("popped: " + top + " -> deque: " + deque);

        // Using pollFirst as safer alternative (returns null if empty)
        Integer first = deque.pollFirst();
        System.out.println("pollFirst (safer pop): " + first + " -> deque: " + deque);
    }

    /** Show iteration order and descending iterator. */
    public void iterateExample() {
        System.out.println("\n=== iterateExample() ===");
        deque.clear();
        deque.add(1);
        deque.add(2);
        deque.add(3);

        System.out.println("Iterating in natural (head->tail) order:");
        for (Integer i : deque) {
            System.out.println(i);
        }

        System.out.println("\nIterating in reverse (tail->head) order using descendingIterator():");
        Iterator<Integer> desc = deque.descendingIterator();
        while (desc.hasNext()) {
            System.out.println(desc.next());
        }
    }

    public static void main(String[] args) {
        ArrayDequeExample ex = new ArrayDequeExample();
        ex.addElements();
        ex.fifoExample();
        ex.lifoExample();
        ex.iterateExample();

        System.out.println("\nNote: ArrayDeque is not thread-safe. Use concurrent queues for multithreaded use.");
    }
}

