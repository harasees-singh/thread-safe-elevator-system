package club.cred.elevatorsystem.state;

import club.cred.elevatorsystem.Elevator;
import club.cred.elevatorsystem.enums.Direction;
import club.cred.elevatorsystem.models.Request;

public interface ElevatorState {
    void move(Elevator elevator);
    void addRequest(Elevator elevator, Request request);
    Direction getDirection();
}
