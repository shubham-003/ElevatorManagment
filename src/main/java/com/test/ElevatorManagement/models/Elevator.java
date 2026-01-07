package com.test.ElevatorManagement.models;

import com.test.ElevatorManagement.Enums.Extras.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.TreeSet;

@Getter
@Setter
public class Elevator {
    int id;
    int currentFloor;
    Set<Integer> upDestinations;
    Set<Integer> downDestinations;
    State state;
    Direction direction;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.upDestinations = new TreeSet<>();
        this.downDestinations = new TreeSet<>();
        this.state = State.IDLE;
        this.direction = Direction.UP;
    }

//    private void addRequest(InternalRequest request) {
//        if(request.destinationFloor > currentFloor) {
//            upDestinations.add(request.destinationFloor);
//        }
//        else {
//            downDestinations.add(request.destinationFloor);
//        }
//    }
}
