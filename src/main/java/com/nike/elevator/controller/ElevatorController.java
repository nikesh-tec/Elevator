package com.nike.elevator.controller;

import com.nike.elevator.models.ElevatorRequest;
import com.nike.elevator.services.ElevatorServices;

public class ElevatorController {
    private ElevatorServices elevatorServices;

    public ElevatorController(ElevatorServices elevatorServices){
        this.elevatorServices=elevatorServices;
    }
    public void submitRequest(ElevatorRequest request){
        elevatorServices.addRequest(request);
    }
    public String getElevatorReq(){
         return elevatorServices.elevatorStaus();
    }
    public void step(){
        elevatorServices.step();
    }
}
