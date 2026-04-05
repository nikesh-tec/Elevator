package com.nike.elevator.services;

import com.nike.elevator.ElevatorConstant;
import com.nike.elevator.models.Direction;
import com.nike.elevator.models.Elevator;
import com.nike.elevator.models.ElevatorRequest;
import com.nike.elevator.models.RequestType;
import com.nike.elevator.strategies.SchedulingStrategies;

import java.util.Iterator;
import java.util.Queue;

public class ElevatorServices {
    private  final Elevator elevator;
    private final SchedulingStrategies schedulingStrategies;

    public ElevatorServices (Elevator elevator,SchedulingStrategies schedulingStrategies){
        this.elevator=elevator;
        this.schedulingStrategies=schedulingStrategies;
    }

    public void addRequest(ElevatorRequest request){
        Queue<ElevatorRequest>elevatorRequests=elevator.getElevatorRequests();
        //do the basic check
        //queue should not be empty
        //handel the duplicate request
        if(request==null){

        }
     elevatorRequests.add(request);
    }

    public  String elevatorStaus(){
        Queue<ElevatorRequest>elevatorRequests=elevator.getElevatorRequests();
        int size=elevatorRequests.size();
        return String.format("Floor=%s, Dir=%s, QueueSize= %s",elevator.getCurrentFloor() ,
                elevator.getDirection(), size);
    }
    public void step(){
            Queue<ElevatorRequest>elevatorRequests=elevator.getElevatorRequests();
            if(elevatorRequests==null||elevatorRequests.isEmpty())
                elevator.setDirection(Direction.IDEL);

            int currentFloor=elevator.getCurrentFloor();
            int targetFloor=schedulingStrategies.getNextStop(elevator);

            if(currentFloor==targetFloor) {
                ProcessArrivalsAtFloor(currentFloor);//some task related to elevator opening and closing;

                if (elevatorRequests.isEmpty()) {
                    elevator.setDirection(Direction.IDEL);
                } else {
                    int newTargetFloor = schedulingStrategies.getNextStop(elevator);
                    if (newTargetFloor > currentFloor) {
                        elevator.setDirection(Direction.UP);
                    } else if (newTargetFloor < currentFloor) {
                        elevator.setDirection(Direction.DOWN);
                    } else {
                        elevator.setDirection(Direction.DOWN);
                    }
                }
                return;
            }

         int newFloor=currentFloor;
            if(targetFloor>currentFloor){
                newFloor=currentFloor+1;
                elevator.setDirection(Direction.UP);
            } else if (targetFloor<currentFloor) {
                newFloor=currentFloor-1;
                elevator.setDirection(Direction.DOWN);
            }

            elevator.setCurrentFloor(newFloor);

        ProcessArrivalsAtFloor(newFloor);

            if (elevatorRequests.isEmpty()){
                elevator.setDirection(Direction.IDEL);
            }

    }

    private void ProcessArrivalsAtFloor(int floor){
        Queue<ElevatorRequest>requestQueue=elevator.getElevatorRequests();

        if(requestQueue==null||requestQueue.isEmpty())
            return;

        Iterator<ElevatorRequest>iterator=requestQueue.iterator();
        while (iterator.hasNext()){
            ElevatorRequest elevatorRequest= iterator.next();

            if (elevatorRequest.getFloorNum()!=floor){
                continue;
            }
            if(elevatorRequest.getRequestType()== RequestType.INTERNAL){
                iterator.remove();
                System.out.println("passenger dropped at the floor "+floor);
            }else {
                double currentWight=elevator.getWeight();
                double capacity=elevator.getCapacity();
                if(ElevatorConstant.avargeWight+currentWight<=capacity){
                    elevator.setWeight(ElevatorConstant.avargeWight+currentWight);
                    System.out.println("passenger boarded at the floor "+floor);
                }else {
                    System.out.println("cannot board the passenger at the floor "+floor+" because  current weight >= capacity");
                }
            }
        }
    }
}
