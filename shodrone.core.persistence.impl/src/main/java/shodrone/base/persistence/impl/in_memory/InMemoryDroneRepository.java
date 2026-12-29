package shodrone.base.persistence.impl.in_memory;

import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemodel.domain.DroneModelName;

import java.util.List;

public class InMemoryDroneRepository implements DroneRepository {
    @Override
    public Drone save(Drone drone) {
        return drone;
    }

    @Override
    public List<Drone> findAllActiveDrones() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Drone findDroneBySerialNumber(DroneSerialNumber droneSerialNumber) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<Drone> findAllActiveDronesForModel(DroneModelName droneModelName) {
        throw new UnsupportedOperationException();
    }
}
