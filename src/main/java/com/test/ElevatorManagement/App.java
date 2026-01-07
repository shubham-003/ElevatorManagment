package com.test.ElevatorManagement;

import com.test.ElevatorManagement.Controller.ElevatorController;
import com.test.ElevatorManagement.Enums.Extras;
import com.test.ElevatorManagement.models.Elevator;
import com.test.ElevatorManagement.models.ExternalRequest;
import com.test.ElevatorManagement.models.Floor;
import com.test.ElevatorManagement.models.InternalRequest;

import java.util.List;

public class App
{
    public static void main( String[] args )
    {
        ElevatorController elevatorController = new ElevatorController(2, 10);

        List<Elevator> elevators =  elevatorController.getElevators();
        elevators.get(0).setCurrentFloor(3);
        elevators.get(0).setDirection(Extras.Direction.UP);
        elevators.get(1).setCurrentFloor(8);
        elevators.get(1).setDirection(Extras.Direction.DOWN);

        elevatorController.addRequest(new ExternalRequest(5, Extras.Direction.UP));
        elevatorController.addRequest(new InternalRequest(1), elevators.get(0));
    }
}
