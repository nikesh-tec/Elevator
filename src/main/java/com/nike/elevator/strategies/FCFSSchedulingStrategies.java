package com.nike.elevator.strategies;

import com.nike.elevator.models.Direction;
import com.nike.elevator.models.Elevator;
import com.nike.elevator.models.ElevatorRequest;

import java.util.Queue;

public class FCFSSchedulingStrategies implements SchedulingStrategies {

    @Override
    public int getNextStop(Elevator elevator) {
       Direction curDirection= elevator.getDirection();
       int curFloor= elevator.getCurrentFloor();

        System.out.println("inside the FCFS scheduling Strategies ...");

        Queue<ElevatorRequest>elevatorRequests= elevator.getElevatorRequests();
        if(elevatorRequests.isEmpty())
        {
            return curFloor;
        }
       int nextFloorReq= elevator.getElevatorRequests().remove().getFloorNum();
        if(nextFloorReq==curFloor)
            return curFloor;

        if(curDirection==Direction.IDEL)
            elevator.setDirection(nextFloorReq>curFloor?Direction.UP:Direction.DOWN);
        else if(curDirection==Direction.UP &&nextFloorReq<curFloor){
            elevator.setDirection(Direction.DOWN);
        }
        else if(nextFloorReq>curFloor){
            elevator.setDirection(Direction.UP);
        }

        return nextFloorReq;
    }
}
