package com.example.backend.models;

import java.util.Queue;

import com.example.backend.states.machinestate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class machine {

    private  String name ;
    private  int id ;
    private  Queue to ;
    private  Queue from ;
    private String color ;
    private machinestate state ;
}
