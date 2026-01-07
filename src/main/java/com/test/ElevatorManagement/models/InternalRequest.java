package com.test.ElevatorManagement.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InternalRequest {
    int destinationFloor;

    public InternalRequest(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }
}
