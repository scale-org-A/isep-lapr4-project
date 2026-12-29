package lapr4.shodrone.api.controller;

import lapr4.shodrone.aggregate.controllers.DroneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for drone operations
 */
@RestController
@RequestMapping("/api/drones")
@CrossOrigin(origins = "*")
public class DroneResource {

    private final DroneService droneService;

    /**
     * Constructor with dependency injection
     */
    public DroneResource() {
        this.droneService = new DroneService();
    }

    /**
     * Get all drone models
     * 
     * @return List of drone models
     */
    @GetMapping("/models")
    public ResponseEntity<List<DroneModelDTO>> getAllDroneModels() {
        try {
            List<DroneModelDTO> models = droneService.getAllDroneModels();
            return ResponseEntity.ok(models);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Get all active drones
     * 
     * @return List of active drones
     */
    @GetMapping
    public ResponseEntity<List<DroneDTO>> getAllActiveDrones() {
        try {
            List<DroneDTO> drones = droneService.getAllActiveDrones();
            return ResponseEntity.ok(drones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Get all active drones for a specific model
     * 
     * @param modelName The name of the drone model
     * @return List of active drones for the specified model
     */
    @GetMapping("/model/{modelName}")
    public ResponseEntity<List<DroneDTO>> getActiveDronesForModel(@PathVariable String modelName) {
        try {
            List<DroneDTO> drones = droneService.getActiveDronesForModel(modelName);
            return ResponseEntity.ok(drones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Add a drone to inventory
     * 
     * @param droneData Map containing drone data
     * @return The created drone
     */
    @PostMapping
    public ResponseEntity<String> addDrone(@RequestBody Map<String, Object> droneData) {
        try {
            String serialNumber = (String) droneData.get("serialNumber");
            String acquisitionDateStr = (String) droneData.get("acquisitionDate");
            String droneModelName = (String) droneData.get("droneModelName");
            
            if (serialNumber == null || acquisitionDateStr == null || droneModelName == null) {
                return ResponseEntity.badRequest().body("Missing required fields");
            }
            
            // Find drone model by name
            DroneModelDTO droneModel = null;
            List<DroneModelDTO> models = droneService.getAllDroneModels();
            for (DroneModelDTO model : models) {
                if (model.droneModelName().equals(droneModelName)) {
                    droneModel = model;
                    break;
                }
            }
            
            if (droneModel == null) {
                return ResponseEntity.badRequest().body("Drone model not found");
            }
            
            // Add drone to inventory using the aggregate controller
            Drone drone = droneService.addDrone(serialNumber, acquisitionDateStr, droneModel);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(serialNumber);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding drone to inventory");
        }
    }

    /**
     * Remove a drone from inventory
     * 
     * @param serialNumber The serial number of the drone to remove
     * @return Success or error message
     */
    @DeleteMapping("/{serialNumber}")
    public ResponseEntity<?> removeDrone(@PathVariable String serialNumber, @RequestBody Map<String, String> requestBody) {
        try {
            String reason = requestBody.get("reason");
            if (reason == null || reason.isEmpty()) {
                return ResponseEntity.badRequest().body("Removal reason is required");
            }
            
            boolean removed = droneService.removeDrone(serialNumber, reason);
            if (removed) {
                return ResponseEntity.ok().body("Drone removed successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Drone not found or could not be removed");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error removing drone from inventory: " + e.getMessage());
        }
    }
}
