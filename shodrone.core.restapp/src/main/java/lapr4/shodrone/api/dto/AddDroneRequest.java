package lapr4.shodrone.api.dto;

import java.time.LocalDate;

/**
 * Data Transfer Object for adding a new drone to inventory
 */
public class AddDroneRequest {
    private String serialNumber;
    private LocalDate acquisitionDate;
    private String droneModelName;
    
    // Constructors
    public AddDroneRequest() {
        // Default constructor for Jackson
    }
    
    public AddDroneRequest(String serialNumber, LocalDate acquisitionDate, String droneModelName) {
        this.serialNumber = serialNumber;
        this.acquisitionDate = acquisitionDate;
        this.droneModelName = droneModelName;
    }
    
    // Getters and setters
    public String getSerialNumber() {
        return serialNumber;
    }
    
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    
    public LocalDate getAcquisitionDate() {
        return acquisitionDate;
    }
    
    public void setAcquisitionDate(LocalDate acquisitionDate) {
        this.acquisitionDate = acquisitionDate;
    }
    
    public String getDroneModelName() {
        return droneModelName;
    }
    
    public void setDroneModelName(String droneModelName) {
        this.droneModelName = droneModelName;
    }
}
