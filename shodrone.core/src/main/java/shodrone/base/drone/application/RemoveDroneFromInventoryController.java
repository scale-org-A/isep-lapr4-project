package shodrone.base.drone.application;

import shodrone.base.drone.domain.DisableDate;
import shodrone.base.drone.domain.DisableReason;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.drone.dto.DroneDTOMapper;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller for removing drones from the inventory.
 *
 */
public class RemoveDroneFromInventoryController {

    private final DroneRepository droneRepository;
    private final DroneDTOMapper mapper;

    /**
     * Constructor for the RemoveDroneFromInventoryController.
     *
     */
    public RemoveDroneFromInventoryController(){
        this.droneRepository= PersistenceContext.repositories().drones();
        this.mapper=new DroneDTOMapper();
    }

    /**
     * Retrieves a list of all active drones in the system.
     *
     * @return A list of DroneDTO objects representing all active drones in the system
     */
    public List<DroneDTO> listActiveDrones(){
        return mapper.toDTOList(droneRepository.findAllActiveDrones());
    }

    /**
     * Removes a drone from the inventory by marking it as disabled.
     *
     * @param droneSerialNumber The serial number of the drone to disable
     * @param disableReason The reason for disabling the drone
     * @return true if the drone was successfully disabled, false otherwise
     */
    public boolean removeDroneFromInventory(String droneSerialNumber, String disableReason){
        Drone drone = droneRepository.findDroneBySerialNumber(new DroneSerialNumber(droneSerialNumber));
        
        boolean updated = drone.removeDroneFromInventory(new DisableReason(disableReason), new DisableDate(LocalDate.now()));
        
        if (updated) {
            droneRepository.save(drone);
        }
        
        return updated;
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

    /**
     * Extracts the model name of a drone from its DTO.
     *
     * @param drone The DroneDTO to extract the model name from
     * @return The model name of the drone as a string
     */
    public String getDroneModel(DroneDTO drone) {
        return mapper.getDroneModel(drone);
    }
}
