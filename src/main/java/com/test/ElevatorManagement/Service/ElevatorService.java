package com.test.ElevatorManagement.Service;

import com.test.ElevatorManagement.Controller.ElevatorController;
import com.test.ElevatorManagement.Enums.Extras;
import com.test.ElevatorManagement.models.Elevator;
import com.test.ElevatorManagement.models.ExternalRequest;

import java.util.List;

public class ElevatorService {

    public Elevator findElevator(List<Elevator> elevators, ExternalRequest request, int floorCount) {
        Elevator finalElevator = null;
        int minDiff = Integer.MAX_VALUE;
        for(Elevator elevator : elevators) {
            if (request.getDirection() == Extras.Direction.UP && elevator.getDirection() == Extras.Direction.UP) {
                if (elevator.getCurrentFloor() <= request.getCurrentFloor()) {
                    int diff = request.getCurrentFloor() - elevator.getCurrentFloor();
                    if (diff < minDiff) {
                        minDiff = diff;
                        finalElevator = elevator;
                    }
                } else {
                    int diff = floorCount + (floorCount - elevator.getCurrentFloor()) + request.getCurrentFloor();
                    if (diff < minDiff) {
                        minDiff = diff;
                        finalElevator = elevator;
                    }
                }
            } else if (request.getDirection() == Extras.Direction.UP && elevator.getDirection() == Extras.Direction.DOWN) {
                if (elevator.getCurrentFloor() >= request.getCurrentFloor()) {
                    int diff = 2 * request.getCurrentFloor() + (elevator.getCurrentFloor() - request.getCurrentFloor());
                    if (diff < minDiff) {
                        minDiff = diff;
                        finalElevator = elevator;
                    }
                } else {
                    int finalDiff = request.getCurrentFloor() + elevator.getCurrentFloor();
                    if (finalDiff < minDiff) {
                        minDiff = finalDiff;
                        finalElevator = elevator;
                    }
                }
            } else if (request.getDirection() == Extras.Direction.DOWN && elevator.getDirection() == Extras.Direction.DOWN) {
                if (elevator.getCurrentFloor() >= request.getCurrentFloor()) {
                    int diff = elevator.getCurrentFloor() - request.getCurrentFloor();
                    if (diff < minDiff) {
                        minDiff = diff;
                        finalElevator = elevator;
                    }
                } else {
                    int diff = floorCount + (floorCount - request.getCurrentFloor()) + elevator.getCurrentFloor();
                    if (diff < minDiff) {
                        minDiff = diff;
                        finalElevator = elevator;
                    }
                }
            } else {
                if (elevator.getCurrentFloor() <= request.getCurrentFloor()) {
                    int finalDiff = 2 * (floorCount - request.getCurrentFloor()) + (request.getCurrentFloor() - elevator.getCurrentFloor());
                    if (finalDiff < minDiff) {
                        minDiff = finalDiff;
                        finalElevator = elevator;
                    }
                } else {
                    int finalDiff = (floorCount - request.getCurrentFloor()) + (floorCount - elevator.getCurrentFloor());
                    if (finalDiff < minDiff) {
                        minDiff = finalDiff;
                        finalElevator = elevator;
                    }
                }
            }
        }

        return finalElevator;
    }

    public void addRequest(Elevator elevator, int floor) {
        if(elevator.getCurrentFloor() <= floor) {
            elevator.getUpDestinations().add(floor);
        }
        else {
            elevator.getDownDestinations().add(floor);
        }
    }
}
