package com.example.backend.models;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import com.example.backend.Obserevers.MachineObserver;

public class MachineQueue implements MachineObserver {
    Queue<Product> products =new LinkedList <> () ;
    private List<Machine> nextMachines ;
     public synchronized void add(Product p) {
        products.add(p);
    }

    public synchronized Product poll() {
        return products.poll();
    }

    public synchronized boolean isEmpty() {
        return products.isEmpty();
    }

    @Override
    public void onMachineReady(Machine machine) {
            if (!products.isEmpty()) {
            Product nextProduct = products.poll();
            // Send to machine service to process
            machine.setReady(false);
            // This should trigger MachineService.processProduct()
        }
    }

    
}
