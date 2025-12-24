package com.example.backend.Services;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.backend.models.Machine;
import com.example.backend.models.Product;
import com.example.backend.states.MachineState;

@Service
class MachineService {
    public void processProduct(Machine machine, Product product) throws InterruptedException {
        machine.setState(MachineState.Busy);
        machine.setColor(product.getColor());
        machine.setCurrentProduct(product);
        // Thread.sleep(machine.getServiceTime());
    }

    public void finishProcessing(Machine machine,Product product) {
        machine.getNext().get(selectQueue(machine)).add(product); 
        machine.setColor(machine.getDefaoultColor());
        machine.setCurrentProduct(null);
    }

    public int serviceTime() {
        return new Random().nextInt(5000) + 1000;
    }

    public int selectQueue(Machine machine) {
        if (machine.getNext() == null || machine.getNext().isEmpty()) {
            throw new IllegalStateException("Machine " + machine.getName() + " has no output queues");
        }
        return new Random().nextInt(machine.getNext().size());
    }

}