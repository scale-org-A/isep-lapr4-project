package lapr4.shodrone.api.dto;

import java.time.LocalDate;

/**
 * Data Transfer Object for Drone information
 */
public record DroneDTO(
    String serialNumber,
    LocalDate acquisitionDate,
    String droneModelName
) {}
