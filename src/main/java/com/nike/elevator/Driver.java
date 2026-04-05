package com.nike.elevator;

import com.nike.elevator.controller.ElevatorController;
import com.nike.elevator.models.*;
import com.nike.elevator.services.ElevatorServices;
import com.nike.elevator.strategies.LookAfterSchedulingStrategies;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Driver {
    public static void main(String[] args) throws InterruptedException {
        Buliding buliding=new Buliding();
        buliding.setId(231l);
        buliding.setAddress("vikev colny,usa");
        buliding.setName("3A,czx half row");
        List<Floor>floorList=new ArrayList<>();
        for(int i=0;i<10;i++){
            Floor floor=new Floor();
            floor.setId(123+i);
            floor.setFloorNum(i);
       floorList.add(floor);
        }
        buliding.setFloors(floorList);

        List<Elevator>elevatorList=new ArrayList<>();
        Elevator elevator=new Elevator();
        elevator.setId(642l);
        elevator.setWeight(0.00);
        elevator.setCurrentFloor(0);
        elevator.setDirection(Direction.IDEL);
        elevator.setCapacity(215);

        Queue<ElevatorRequest>requestQueue=new LinkedList<>();

        ElevatorRequest elevatorRequest = new ElevatorRequest();
        elevatorRequest.setId(45l);
        elevatorRequest.setDirection(Direction.UP);
        elevatorRequest.setRequestType(RequestType.EXTERNAL);
        elevatorRequest.setFloorNum(6);
        requestQueue.add(elevatorRequest);
        ElevatorRequest elevatorRequest1 = new ElevatorRequest();

        elevatorRequest1.setId(46l);
        elevatorRequest1.setDirection(Direction.UP);
        elevatorRequest1.setRequestType(RequestType.EXTERNAL);
        elevatorRequest1.setFloorNum(5);
        requestQueue.add(elevatorRequest1);
        ElevatorRequest elevatorRequest2 = new ElevatorRequest();
        elevatorRequest2.setId(47l);
        elevatorRequest2.setDirection(Direction.DOWN);
        elevatorRequest2.setRequestType(RequestType.INTERNAL);
        elevatorRequest2.setFloorNum(2);
        requestQueue.add(elevatorRequest2);

        elevator.setElevatorRequests(requestQueue);
        elevatorList.add(elevator);
        buliding.setElevators(elevatorList);

        LookAfterSchedulingStrategies  schedulingStrategies=new LookAfterSchedulingStrategies();

        ElevatorServices elevatorServices=new ElevatorServices(elevator,schedulingStrategies);

        ElevatorController  elevatorController=new ElevatorController(elevatorServices);

        elevatorController.submitRequest(elevatorRequest);
        elevatorController.submitRequest(elevatorRequest1);
        elevatorController.submitRequest(elevatorRequest2);

        for(int i=0;i<10;i++){
            System.out.println("Tick "+i+" : "+elevatorController.getElevatorReq());
            elevatorServices.step();
            Thread.sleep(200);
        }

        System.out.println("final status :  "+elevatorController.getElevatorReq());
    }
}
