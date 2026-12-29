package lapr4.shodrone.api.controller;

import lapr4.shodrone.aggregate.controllers.DroneModelService;
import lapr4.shodrone.aggregate.controllers.DroneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller for drone model operations
 */
@RestController
@RequestMapping("/api/drone-models")
@CrossOrigin(origins = "*")
public class DroneModelResource {

    private final DroneModelService droneModelService;
    private final DroneService droneService;

    /**
     * Constructor with dependency injection
     */
    public DroneModelResource() {
        this.droneModelService = new DroneModelService();
        this.droneService = new DroneService();
    }

    /**
     * Get all drone models
     * 
     * @return List of drone models
     */
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllDroneModels() {
        try {
            List<DroneModelDTO> models = droneService.getAllDroneModels();
            List<Map<String, Object>> formattedModels = models.stream().map(model -> {
                Map<String, Object> formattedModel = new HashMap<>();
                formattedModel.put("id", model.droneModelID());
                formattedModel.put("name", model.droneModelName());
                formattedModel.put("modelName", model.droneModelName()); // Add modelName for frontend compatibility
                formattedModel.put("droneModelName", model.droneModelName()); // Add droneModelName for completeness
                formattedModel.put("languageId", model.languageId());
                formattedModel.put("droneWindBehaviours", model.droneWindBehaviours());
                return formattedModel;
            }).collect(Collectors.toList());
            return ResponseEntity.ok(formattedModels);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get all programming languages
     * 
     * @return List of programming languages
     */
    @GetMapping("/programming-languages")
    public ResponseEntity<List<ProgrammingLanguageDTO>> getAllProgrammingLanguages() {
        try {
            List<ProgrammingLanguageDTO> languages = droneModelService.getAllProgrammingLanguages();
            return ResponseEntity.ok(languages);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Create a new drone model
     *
     * @param modelData Map containing drone model data
     * @return The created drone model
     */
    @PostMapping
    public ResponseEntity<String> createDroneModel(@RequestBody Map<String, Object> modelData) {
        try {
            String name = (String) modelData.get("name");
            Object programLangIdObj = modelData.get("programmingLanguageId");
            if(programLangIdObj == null){
                return ResponseEntity.badRequest().body("programmingLanguageId is required");
            }
            String programmingLanguageId = programLangIdObj.toString();
            List<Map<String, Object>> windBehaviorsData = (List<Map<String, Object>>) modelData.get("windBehaviors");
            
            if (name == null || programmingLanguageId == null || windBehaviorsData == null) {
                return ResponseEntity.badRequest().body("Missing required fields");
            }
            
            // Find programming language by ID
            ProgrammingLanguageDTO language = null;
            List<ProgrammingLanguageDTO> languages = droneModelService.getAllProgrammingLanguages();
            for (ProgrammingLanguageDTO lang : languages) {
                if (String.valueOf(lang.languageID()).equals(programmingLanguageId)) {
                    language = lang;
                    break;
                }
            }
            
            if (language == null) {
                return ResponseEntity.badRequest().body("Programming language not found");
            }
            
            // Create wind behaviors
            List<Double> maxSpeeds = new ArrayList<>();
            List<Double> minSpeeds = new ArrayList<>();
            List<Double> drifts = new ArrayList<>();
            List<Boolean> safeToFly = new ArrayList<>();
            
            for (Map<String, Object> behavior : windBehaviorsData) {
                maxSpeeds.add(Double.valueOf(behavior.get("maxSpeed").toString()));
                minSpeeds.add(Double.valueOf(behavior.get("minSpeed").toString()));
                drifts.add(Double.valueOf(behavior.get("drift").toString()));
                safeToFly.add(Boolean.valueOf(behavior.get("safeToFly").toString()));
            }

            int quantity = Integer.parseInt(modelData.get("quantity").toString());

            // Create drone model using the aggregate controller
            DroneModel droneModel = droneModelService.createDroneModel(
                name, maxSpeeds, minSpeeds, drifts, safeToFly, language, quantity);
                
            return ResponseEntity.status(HttpStatus.CREATED).body(name);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating drone model");
        }
    }
}
