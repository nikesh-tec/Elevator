package com.nike.elevator.strategies;

import com.nike.elevator.models.Direction;
import com.nike.elevator.models.Elevator;
import com.nike.elevator.models.ElevatorRequest;
import com.nike.elevator.models.RequestType;

import java.util.Queue;

public class LookAfterSchedulingStrategies implements SchedulingStrategies{
    @Override
    public int getNextStop(Elevator elevator) {

        Queue<ElevatorRequest> requests = elevator.getElevatorRequests();
        int currentFloor = elevator.getCurrentFloor();
        System.out.println("inside look after scheduling strategies  ...");
        if (requests.isEmpty())
            return currentFloor;

        ElevatorRequest primaryRequest = requests.peek();
        int primaryFloor = primaryRequest.getFloorNum();
        Direction direction;
        if (primaryFloor > currentFloor) {
            direction = Direction.UP;
        } else if (primaryFloor < currentFloor) {
            direction = Direction.DOWN;
        } else {
            return currentFloor;
        }

        Integer nextFloorReq = null;

        for (ElevatorRequest request : requests) {
            int reqFloor = request.getFloorNum();
            if (direction == Direction.UP && reqFloor > currentFloor && reqFloor <= primaryFloor) {
                if ((request.getRequestType() == RequestType.INTERNAL) ||
                        (request.getRequestType() == RequestType.EXTERNAL && request.getDirection() == Direction.UP)) {
                    if (nextFloorReq == null || nextFloorReq > reqFloor) {
                        nextFloorReq = reqFloor;
                    }
                }
            } else if (direction == Direction.DOWN && reqFloor < currentFloor && reqFloor >= primaryFloor) {
                if ((request.getRequestType() == RequestType.INTERNAL) ||
                        (request.getRequestType() == RequestType.EXTERNAL && request.getDirection() == Direction.DOWN)) {
                    if (nextFloorReq == null || nextFloorReq < reqFloor) {
                        nextFloorReq = reqFloor;
                    }
                }
            }

        }
  return (nextFloorReq==null?primaryFloor:nextFloorReq);
    }
}
