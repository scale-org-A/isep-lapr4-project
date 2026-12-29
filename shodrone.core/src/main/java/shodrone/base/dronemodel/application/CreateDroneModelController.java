package shodrone.base.dronemodel.application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTOMapper;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.user_management.domain.Roles;

/**
 * Controller for creating drone models.
 *
 */
@UseCaseController
public class CreateDroneModelController {

    private final DroneModelRepository droneModelRepository;
    private final ProgrammingLanguageRepository programmingLanguageRepository;
    private final ProgrammingLanguageDTOMapper mapper;
    private final AuthorizationService authz;


    /**
     * Constructor for the CreateDroneModelController.
     *
     */
    public CreateDroneModelController(){
        this.droneModelRepository= PersistenceContext.repositories().droneModels();
        this.programmingLanguageRepository=PersistenceContext.repositories().programmingLanguages();
        this.mapper=new ProgrammingLanguageDTOMapper();
        this.authz = AuthzRegistry.authorizationService();
    }

    /**
     * Creates a list of DroneWindBehaviour objects from the provided parameters.
     *
     * @param maxSpeeds List of maximum wind speeds the drone can operate in (in km/h)
     * @param minSpeeds List of minimum wind speeds the drone can operate in (in km/h)
     * @param drifts List of wind drift values the drone can tolerate
     * @param safeToFly List of boolean flags indicating if it's safe to fly in these conditions
     * @return A list of DroneWindBehaviour domain objects
     */
    public List<DroneWindBehaviour> createWindBehaviourList(List<Double> maxSpeeds, List<Double> minSpeeds, List<Double> drifts, List<Boolean> safeToFly){
        List<DroneWindBehaviour> list=new ArrayList<>();
        for(int i=0; i< maxSpeeds.size(); i++){
            DroneWindBehaviour dwb=new DroneWindBehaviour(maxSpeeds.get(i), minSpeeds.get(i),drifts.get(i), safeToFly.get(i));
            list.add(dwb);
        }
        return list;
    }

    /**
     * Creates a new drone model.
     *
     * @param name The name of the drone model
     * @param droneWindBehaviourList List of wind behaviors the drone model supports
     * @param language The programming language used by this drone model
     * @return The newly created and persisted DroneModel entity
     */
    public DroneModel createDroneModel(String name, List<DroneWindBehaviour> droneWindBehaviourList, ProgrammingLanguageDTO language, Quantity initialQuantityInStock) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return createAndSaveDroneModel(name, droneWindBehaviourList, language, initialQuantityInStock);
    }

    /**
     * Creates a new drone model with the provided parameters and saves it to the repository.
     *
     * @param name The name of the drone model
     * @param droneWindBehaviourList List of wind behaviors the drone model supports
     * @param language The programming language DTO containing the ID of the language to use
     * @return The newly created and persisted DroneModel entity
     */
    public DroneModel createAndSaveDroneModel(String name, List<DroneWindBehaviour> droneWindBehaviourList, ProgrammingLanguageDTO language, Quantity initialQuantityInStock) {

        try {
            DroneModelName droneModelName = new DroneModelName(name);
            ProgrammingLanguage programmingLanguage = programmingLanguageRepository.findProgrammingLanguageByID(language.languageID());
            DroneModel dm = new DroneModel(droneModelName, droneWindBehaviourList, programmingLanguage, initialQuantityInStock, 2);
            return droneModelRepository.save(dm);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("A drone model with this name already exists.");
        }
    }

    /**
     * Retrieves a list of all programming languages available in the system.
     *
     * @return A list of ProgrammingLanguageDTO objects representing all available languages
     */
    public List<ProgrammingLanguageDTO> listProgrammingLanguages() {
        List<ProgrammingLanguage> programmingLanguages = new ArrayList<>();
        programmingLanguageRepository.findAll().forEach(programmingLanguages::add);
        return mapper.toDTOList(programmingLanguages);
    }
}
