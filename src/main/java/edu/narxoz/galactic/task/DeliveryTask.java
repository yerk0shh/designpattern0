package edu.narxoz.galactic.task;

import edu.narxoz.galactic.bodies.CelestialBody;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.Drone;

public class DeliveryTask {

    private CelestialBody origin;
    private CelestialBody destination;
    private Cargo cargo;
    private TaskState state;
    private Drone assignedDrone;

    public DeliveryTask(CelestialBody origin, CelestialBody destination, Cargo cargo) {
        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        this.state = TaskState.CREATED;
        this.assignedDrone = null;
    }

    public CelestialBody getOrigin() {
        return origin;
    }

    public CelestialBody getDestination() {
        return destination;
    }
    public Cargo getCargo() {
        return cargo;
    }
    public TaskState getState() {
        return state;
    }

    public Drone getAssignedDrone() {
        return assignedDrone;
    }

    void setState(TaskState state) {
        this.state = state;
    }
    void setAssignedDrone(Drone assignedDrone) {
        this.assignedDrone = assignedDrone;
    }

    public double estimateTime(){
        if(assignedDrone == null){
            throw new IllegalStateException("assignedDrone is null");
        }
        if(assignedDrone.speedkmPerMin()<= 0){
            throw new IllegalStateException("invalis speed");
        }
        return origin.distanceTo(destination) / assignedDrone.speedkmPerMin();
    }
}
