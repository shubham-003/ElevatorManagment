package com.test.ElevatorManagement.models;

import com.test.ElevatorManagement.Enums.Extras.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExternalRequest {
    int currentFloor;
    Direction direction;

    public ExternalRequest(int currentFloor, Direction direction) {
        this.currentFloor = currentFloor;
        this.direction = direction;
    }
}
