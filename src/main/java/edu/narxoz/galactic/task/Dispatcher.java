package edu.narxoz.galactic.task;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;

public class Dispatcher {

    public Result assignTask(DeliveryTask task, Drone drone) {

        if (task == null || drone == null) {
            return new Result(false, "Task or Drone is null");
        }

        if (drone.getStatus() != DroneStatus.IDLE) {
            return new Result(false, "DroneStatus is not IDLE");
        }

        if (task.getState() != TaskState.CREATED) {
            return new Result(false, "Task state is not CREATED");
        }

        if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()) {
            return new Result(false, "Cargo is too large");
        }

        task.setAssignedDrone(drone);
        task.setState(TaskState.ASSIGNED);
        drone.setStatus(DroneStatus.IN_FLIGHT);

        return new Result(true, null);
    }

    public Result completeTask(DeliveryTask task) {

        if (task == null) {
            return new Result(false, "Task is null");
        }

        if (task.getState() != TaskState.ASSIGNED) {
            return new Result(false, "Task not assigned");
        }

        if (task.getAssignedDrone() == null) {
            return new Result(false, "No drone assigned");
        }

        if (task.getAssignedDrone().getStatus() != DroneStatus.IN_FLIGHT) {
            return new Result(false, "Drone not in flight");
        }

        task.setState(TaskState.DONE);
        task.getAssignedDrone().setStatus(DroneStatus.IDLE);

        return new Result(true, null);
    }
}
