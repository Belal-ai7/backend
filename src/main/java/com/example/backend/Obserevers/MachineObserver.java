package com.example.backend.Obserevers;

import com.example.backend.models.Machine;
import com.example.backend.models.Product;

public interface MachineObserver {
    void onMachineReady(Machine machine);
}
