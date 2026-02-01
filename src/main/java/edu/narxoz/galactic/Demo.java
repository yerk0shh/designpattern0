package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.Dispatcher;
import edu.narxoz.galactic.task.Result;
import edu.narxoz.galactic.task.DeliveryTask;

public class Demo {

    public static void main(String[] args) {
        Planet earth = new Planet("Earth", 0, 0, "Oxygen");
        SpaceStation iss = new SpaceStation("ISS", 100, 0, 5);

        Cargo cargo = new Cargo(20, "Medical supplies");

        DeliveryTask task = new DeliveryTask(earth, iss, cargo);

        Drone lightDrone = new LightDrone("LD-1", 10);
        Drone heavyDrone = new HeavyDrone("HD-1", 50);

        Dispatcher dispatcher = new Dispatcher();

        Result r1 = dispatcher.assignTask(task, lightDrone);
        System.out.println("LightDrone assignment: " + r1.ok() + " | reason: " + r1.reason());

        Result r2 = dispatcher.assignTask(task, heavyDrone);
        System.out.println("HeavyDrone assignment: " + r2.ok());

        double time = task.estimateTime();
        System.out.println("Estimated time: " + time + " minutes");

        Result r3 = dispatcher.completeTask(task);
        System.out.println("Completion result: " + r3.ok());

        System.out.println("Final drone status: " + heavyDrone.getStatus());
        System.out.println("Final task state: " + task.getState());
    }
}
