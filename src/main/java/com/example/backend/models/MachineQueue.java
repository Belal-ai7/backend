package com.example.backend.models;

import java.util.LinkedList;
import java.util.Queue;

public class MachineQueue {
    Queue<Product> queue =new LinkedList <> () ;
     public synchronized void add(Product p) {
        queue.add(p);
    }

    public synchronized Product poll() {
        return queue.poll();
    }

    public synchronized boolean isEmpty() {
        return queue.isEmpty();
    }
}
