package com.test.ElevatorManagement.Controller;

import com.sun.net.httpserver.Request;
import com.test.ElevatorManagement.Service.ElevatorService;
import com.test.ElevatorManagement.models.Elevator;
import com.test.ElevatorManagement.models.ExternalRequest;
import com.test.ElevatorManagement.models.Floor;
import com.test.ElevatorManagement.models.InternalRequest;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ElevatorController {
    List<Elevator> elevators;
    List<Floor> floors;
    int elevatorCount;
    int floorCount;
    ElevatorService elevatorService;

    public ElevatorController(int elevatorCount, int floorCount) {
        this.elevators = new ArrayList<>();
        this.floors = new ArrayList<>();
        this.elevatorCount = elevatorCount;
        this.floorCount = floorCount;
        setElevatorsAndFloors();
    }

    private void setElevatorsAndFloors() {
        for(int i = 1; i <= elevatorCount; i++) {
            Elevator elevator = new Elevator(i);
            elevators.add(elevator);
        }
        for(int i = 0; i <= floorCount; i++) {
            Floor floor = new Floor(i);
            floors.add(floor);
        }
    }

    public void addRequest(ExternalRequest request) {
        Elevator elevator = elevatorService.findElevator(elevators, request, floorCount);
        elevatorService.addRequest(elevator, request.getCurrentFloor());

    }

    public void addRequest(InternalRequest request, Elevator elevator) {
        elevatorService.addRequest(elevator, request.getDestinationFloor());
    }

//    public void step() {
//        for(Elevator elevator : elevators) { {
//            if(elevator.getCurrentFloor() < elevator.)
//        }
//    }
}
