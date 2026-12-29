package shodrone.base.persistence.impl.in_memory;

import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.repositories.DroneModelRepository;

import java.util.List;

public class InMemoryDroneModelRepository implements DroneModelRepository{

    @Override
    public DroneModel save(DroneModel droneModel) {
        return droneModel; //this needs to be changed
    }

    @Override
    public List<DroneModel> findAllDroneModels(){
        throw new UnsupportedOperationException();
    }

    @Override
    public DroneModel findDroneModelByID(Long Id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public DroneModel findDroneModelByName(String name) {
        throw new UnsupportedOperationException();
    }
}
