package club.cred.elevatorsystem.observer;

import club.cred.elevatorsystem.Elevator;

public class ElevatorDisplay implements ElevatorObserver {

    @Override
    public void update(Elevator elevator) {
        System.out.println("[DISPLAY] Elevator " + elevator.getId() +
                " | Current Floor: " + elevator.getCurrentFloor() +
                " | Direction: " + elevator.getDirection());
    }
}
