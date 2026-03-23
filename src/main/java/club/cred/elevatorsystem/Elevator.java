package club.cred.elevatorsystem;

import club.cred.elevatorsystem.enums.Direction;
import club.cred.elevatorsystem.models.Request;
import club.cred.elevatorsystem.observer.ElevatorObserver;
import club.cred.elevatorsystem.state.ElevatorState;
import club.cred.elevatorsystem.state.IdleState;
import lombok.Data;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

public class Elevator implements Runnable {

    @Getter
    private final int id;
    private AtomicInteger currentFloor;
    private ElevatorState state;
    private volatile boolean isRunning = true;

    @Getter
    private final TreeSet<Integer> upRequests;
    @Getter
    private final TreeSet<Integer> downRequests;

    private final List<ElevatorObserver> observers = new ArrayList<>();

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = new AtomicInteger(1);
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a, b) -> b - a);
        this.state = new IdleState();
    }

    public void addObserver(ElevatorObserver elevatorObserver) {
        this.observers.add(elevatorObserver);
        elevatorObserver.update(this);
    }

    public void notifyObservers() {
        for (ElevatorObserver elevatorObserver : this.observers) {
            elevatorObserver.update(this);
        }
    }

    public void setState(ElevatorState state) {
        this.state = state;
        notifyObservers();
    }

    public void move() {
        state.move(this);
    }

    public Direction getDirection() {
        return state.getDirection();
    }

    public synchronized void addRequest(Request request) {
        System.out.println("Elevator " + this.id + " processing: " + request);
        state.addRequest(this, request);
    }

    public void setCurrentFloor( int floor) {
        this.currentFloor.set(floor);
        notifyObservers();
    }

    public int getCurrentFloor() {
        return this.currentFloor.get();
    }

    public void stopElevator() {
        this.isRunning = false;
    }

    @Override
    public void run() {
        while(isRunning) {
            move();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                isRunning = false;
            }
        }
    }
}
