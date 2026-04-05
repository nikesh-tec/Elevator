package com.nike.elevator.strategies;

import com.nike.elevator.models.Elevator;

public interface SchedulingStrategies {

     int getNextStop(Elevator elevator);
}
