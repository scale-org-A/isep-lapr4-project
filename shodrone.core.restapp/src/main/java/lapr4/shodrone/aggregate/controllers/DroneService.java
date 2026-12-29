package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.drone.application.AddDroneToInventoryController;
import shodrone.base.drone.application.ListDronesFromInventoryController;
import shodrone.base.drone.application.RemoveDroneFromInventoryController;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Aggregate controller for
 * drone operations
 */
@Service
public class DroneService {

    private final AddDroneToInventoryController addDroneController;
    private final ListDronesFromInventoryController listDronesController;
    private final RemoveDroneFromInventoryController removeDroneController;

    /**
     * Constructor with dependency injection
     */
    public DroneService() {
        this.addDroneController = new AddDroneToInventoryController();
        this.listDronesController = new ListDronesFromInventoryController();
        this.removeDroneController = new RemoveDroneFromInventoryController();
    }

    /**
     * Get all drone models
     * 
     * @return List of all drone models
     */
    public List<DroneModelDTO> getAllDroneModels() {
        return addDroneController.listDroneModels();
    }

    /**
     * Get all active drones
     * 
     * @return List of all active drones
     */
    public List<DroneDTO> getAllActiveDrones() {
        return removeDroneController.listActiveDrones();
    }

    /**
     * Get all active drones for a specific model
     * 
     * @param modelName The name of the drone model
     * @return List of active drones for the specified model
     */
    public List<DroneDTO> getActiveDronesForModel(String modelName) {
        return listDronesController.listActiveDronesFromModel(modelName);
    }

    /**
     * Add a new drone to inventory
     * 
     * @param serialNumber The serial number of the drone
     * @param acquisitionDate The acquisition date in format yyyy-MM-dd
     * @param droneModel The drone model DTO
     * @return The created drone
     */
    public Drone addDrone(String serialNumber, String acquisitionDate, DroneModelDTO droneModel) {
        LocalDate date = LocalDate.parse(acquisitionDate, DateTimeFormatter.ISO_DATE);
        return addDroneController.addDroneToInventory(serialNumber, date, droneModel);
    }

    /**
     * Remove a drone from inventory
     * 
     * @param serialNumber The serial number of the drone to remove
     * @param reason The reason for removal
     * @return true if successful, false otherwise
     */
    public boolean removeDrone(String serialNumber, String reason) {
        return removeDroneController.removeDroneFromInventory(serialNumber, reason);
    }

    /**
     * Get drone serial number from DTO
     * 
     * @param drone The drone DTO
     * @return The serial number
     */
    public String getDroneSerialNumber(DroneDTO drone) {
        return removeDroneController.getDroneSerialNumber(drone);
    }

    /**
     * Get drone status from DTO
     * 
     * @param drone The drone DTO
     * @return The status
     */
    public String getDroneStatus(DroneDTO drone) {
        return removeDroneController.getDroneStatus(drone);
    }

    /**
     * Get drone acquisition date from DTO
     * 
     * @param drone The drone DTO
     * @return The acquisition date
     */
    public String getDroneAcquisitionDate(DroneDTO drone) {
        return removeDroneController.getDroneAcquisitionDate(drone);
    }

    /**
     * Get drone model name from DTO
     * 
     * @param drone The drone DTO
     * @return The model name
     */
    public String getDroneModel(DroneDTO drone) {
        return removeDroneController.getDroneModel(drone);
    }
}
