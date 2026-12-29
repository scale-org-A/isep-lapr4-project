// File: shodrone/base/droneusage/dto/PreventiveMaintenanceDTO.java
package shodrone.base.drone.dto;

/**
 * DTO for listing drones requiring preventive maintenance.
 */
public record PreventiveMaintenanceDTO(
    String serialNumber,
    String modelName,
    String usageTime,       // e.g. "120:30"
    int thresholdHours
) {}
