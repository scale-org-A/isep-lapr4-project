package shodrone.base.drone.repositories;

import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.dronemodel.domain.DroneModelName;

import java.util.List;

public interface DroneRepository {

    Drone save(Drone drone);

    List<Drone> findAllActiveDrones();

    Drone findDroneBySerialNumber(DroneSerialNumber droneSerialNumber);

    List<Drone> findAllActiveDronesForModel(DroneModelName droneModelName);
}
