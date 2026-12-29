package shodrone.base.drone.application;

import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.drone.dto.DroneDTOMapper;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.dto.DroneModelDTOMapper;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;


import java.util.List;

/**
 * Controller for listing drones from the inventory.
 *
 */
public class ListDronesFromInventoryController {

    private final DroneRepository droneRepository;
    private final DroneModelRepository droneModelRepository;
    private final DroneModelDTOMapper modelMapper;
    private final DroneDTOMapper mapper;

    /**
     * Constructor for the  ListDronesFromInventoryController.
     */
    public ListDronesFromInventoryController(){
        this.droneRepository= PersistenceContext.repositories().drones();
        this.mapper=new DroneDTOMapper();
        this.droneModelRepository=PersistenceContext.repositories().droneModels();
        this.modelMapper=new DroneModelDTOMapper();
    }

    /**
     * Retrieves a list of all drone models available in the system.
     *
     * @return A list of DroneModelDTO objects representing all drone models in the system
     */
    public List<DroneModelDTO> listDroneModels(){
        return modelMapper.toDTOList(droneModelRepository.findAllDroneModels());
    }

    /**
     * Retrieves a list of all active drones for a specific drone model.
     *
     * @param droneModelName The name of the drone model to filter by
     * @return A list of DroneDTO objects representing active drones of the specified model
     */
    public List<DroneDTO> listActiveDronesFromModel(String droneModelName){
        return mapper.toDTOList(droneRepository.findAllActiveDronesForModel(new DroneModelName(droneModelName)));
    }

    /**
     * Extracts the name of a drone model from its DTO.
     *
     * @param droneModelDTO The DroneModelDTO to extract the name from
     * @return The name of the drone model as a string
     */
    public String getDroneModelName(DroneModelDTO droneModelDTO){
        return modelMapper.getDroneModelName(droneModelDTO);
    }

    /**
     * Extracts the serial number of a drone from its DTO.
     *
     * @param selected The DroneDTO to extract the serial number from
     * @return The serial number of the drone as a string
     */
    public String getDroneSerialNumber(DroneDTO selected) {
        return mapper.getDroneSerialNumber(selected);
    }

    /**
     * Extracts the status of a drone from its DTO.
     *
     * @param drone The DroneDTO to extract the status from
     * @return The status of the drone as a string
     */
    public String getDroneStatus(DroneDTO drone) {
        return mapper.getDroneStatus(drone);
    }

    /**
     * Extracts the acquisition date of a drone from its DTO.
     *
     * @param drone The DroneDTO to extract the acquisition date from
     * @return The acquisition date of the drone as a string
     */
    public String getDroneAcquisitionDate(DroneDTO drone) {
        return mapper.getDroneAcquisitionDate(drone);
    }

}
