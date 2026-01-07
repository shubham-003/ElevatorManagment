package com.test.ElevatorManagement.models;

import com.test.ElevatorManagement.Controller.ElevatorController;
import com.test.ElevatorManagement.Service.ElevatorService;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Floor {
    ElevatorController elevatorController;
    ElevatorService elevatorService;
    int floorNumber;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
    }
//
//    public void addRequest(ExternalRequest request) {
//        Elevator elevator = elevatorService.findElevator(elevatorController.getElevators(), request);
//        elevatorService.addRequest(elevator, request.getCurrentFloor());
//    }
}
