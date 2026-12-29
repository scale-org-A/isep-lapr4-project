package shodrone.base.dronemodel.repositories;

import shodrone.base.dronemodel.domain.DroneModel;

import java.util.List;

public interface DroneModelRepository  {
    DroneModel save(DroneModel droneModel);

    List<DroneModel> findAllDroneModels();

    DroneModel findDroneModelByID(Long Id);

    DroneModel findDroneModelByName(String name);


}
