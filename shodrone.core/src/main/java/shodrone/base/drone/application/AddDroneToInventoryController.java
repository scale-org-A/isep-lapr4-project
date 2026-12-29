package shodrone.base.drone.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import org.springframework.dao.DataIntegrityViolationException;
import shodrone.base.drone.domain.AcquisitionDate;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceRecord;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.dto.DroneModelDTOMapper;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for adding a new drone to the inventory.
 *
 */
@UseCaseController
public class AddDroneToInventoryController {
    private final DroneRepository droneRepository;
    private final DroneModelRepository droneModelRepository;
    private final DroneModelDTOMapper mapper;
    private final AuthorizationService authz;

    /**
     * Constructor for the AddDroneToInventoryController.
     *
     */
    public AddDroneToInventoryController(){
        this.droneRepository=PersistenceContext.repositories().drones();
        this.droneModelRepository= PersistenceContext.repositories().droneModels();
        this.mapper=new DroneModelDTOMapper();
        this.authz = AuthzRegistry.authorizationService();
    }

    /**
     * Adds a new drone to the inventory.
     *
     * 
     * @param serialNumber The unique serial number of the drone
     * @param acquisitionDate The date when the drone was acquired
     * @param droneModel The name of the drone model
     * @return The newly created and persisted Drone entity
     */
    public Drone addDroneToInventory(String serialNumber, LocalDate acquisitionDate, DroneModelDTO droneModel){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return addAndSaveDroneToInventory(serialNumber, acquisitionDate, droneModel);
    }

    /**
     * Creates a new drone with the provided information and saves it to the repository.
     *
     * @param serialNumber The unique serial number of the drone
     * @param acquisitionDate The date when the drone was acquired
     * @param droneModel The name of the drone model to associate with this drone
     * @return The newly created and persisted Drone entity
     */
    public Drone addAndSaveDroneToInventory(String serialNumber, LocalDate acquisitionDate, DroneModelDTO droneModel){
        try {
            List<DroneMaintenanceRecord> listDmr=new ArrayList<>();
            DroneModel dm=findDroneModelByName(droneModel.droneModelName());
            DroneSerialNumber dsr=new DroneSerialNumber(serialNumber);
            AcquisitionDate date=new AcquisitionDate(acquisitionDate);

            Drone drone=new Drone(dsr,date,listDmr,dm);

            return droneRepository.save(drone);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("A drone with this serial number already exists.");
        }
    }

    /**
     * Retrieves a list of all drone model names available in the system.
     *
     * @return A list of drone model names as strings
     */
    public List<DroneModelDTO> listDroneModels(){
        return mapper.toDTOList(droneModelRepository.findAllDroneModels());
    }
    /**
     * Finds a drone model by its name.
     *
     * @param name The name of the drone model to find
     * @return The DroneModel domain entity with the specified name
     */
    public DroneModel findDroneModelByName(String name){
        return droneModelRepository.findDroneModelByName(name);
    }

}
