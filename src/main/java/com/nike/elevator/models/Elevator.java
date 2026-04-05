package com.nike.elevator.models;

import java.util.Queue;

public class Elevator extends BaseModel {

    private String name;
    private Direction direction;
    private int currentFloor;
    private Queue<ElevatorRequest>elevatorRequests;
    private double weight;
    private int capacity;
    private Panel panel;
    private ElevatorSensor elevatorSensor;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Queue<ElevatorRequest> getElevatorRequests() {
        return elevatorRequests;
    }

    public void setElevatorRequests(Queue<ElevatorRequest> elevatorRequests) {
        this.elevatorRequests = elevatorRequests;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Panel getPanel() {
        return panel;
    }

    public void setPannel(Panel panel) {
        this.panel = panel;
    }

    public ElevatorSensor getElevatorSensor() {
        return elevatorSensor;
    }

    public void setElevatorSensor(ElevatorSensor elevatorSensor) {
        this.elevatorSensor = elevatorSensor;
    }
}
