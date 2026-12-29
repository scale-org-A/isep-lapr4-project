package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.dronemodel.application.CreateDroneModelController;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;

import java.util.List;

/**
 * Aggregate controller for drone model operations
 */
@Service
public class DroneModelService {

    private final CreateDroneModelController createDroneModelController;

    /**
     * Constructor with dependency injection
     */
    public DroneModelService() {
        this.createDroneModelController = new CreateDroneModelController();
    }

    /**
     * Create a new drone model
     * 
     * @param name The name of the drone model
     * @param maxSpeeds List of maximum wind speeds the drone can operate in (in km/h)
     * @param minSpeeds List of minimum wind speeds the drone can operate in (in km/h)
     * @param drifts List of wind drift values the drone can tolerate
     * @param safeToFly List of boolean flags indicating if it's safe to fly in these conditions
     * @param language The programming language used by this drone model
     * @return The created drone model
     */
    public DroneModel createDroneModel(String name, List<Double> maxSpeeds, List<Double> minSpeeds, 
                                      List<Double> drifts, List<Boolean> safeToFly, 
                                      ProgrammingLanguageDTO language, int initialQuantity) {
        
        // Create wind behavior list
        List<DroneWindBehaviour> windBehaviours = createDroneModelController.createWindBehaviourList(
            maxSpeeds, minSpeeds, drifts, safeToFly
        );
        
        // Create and save the drone model
        return createDroneModelController.createDroneModel(name, windBehaviours, language, new Quantity(initialQuantity));
    }

    /**
     * Get all available programming languages
     * 
     * @return List of programming languages
     */
    public List<ProgrammingLanguageDTO> getAllProgrammingLanguages() {
        return createDroneModelController.listProgrammingLanguages();
    }
}
