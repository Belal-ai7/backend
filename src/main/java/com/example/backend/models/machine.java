package com.example.backend.models;

import java.util.List;

import com.example.backend.states.MachineState;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Machine {

    private  String name ;
    private  int id ;
    private  List<MachineQueue> to ;
    private  List<MachineQueue> from ;
    private String color ;
    private Product currentProduct ;
    private MachineState state ;
}
