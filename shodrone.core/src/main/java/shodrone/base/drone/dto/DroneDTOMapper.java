package shodrone.base.drone.dto;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import shodrone.base.drone.domain.Drone;

/**
 * Mapper class for converting between Drone domain objects and DTOs.
 *
 */
public class DroneDTOMapper {

    
    /**
     * Converts a Drone domain entity to a DroneDTO.
     *
     * @param drone The Drone domain entity to convert
     * @return A new DroneDTO containing the drone's data
     */
    public DroneDTO toDTO(final Drone drone) {
        String droneModel      = drone.getDroneModel().toString();
        String droneStatus     = drone.getDroneStatus().toString();
        LocalDate acquisitionDate = drone.getAcquisitionDate().getAcquisitionDate();
        LocalDate disableDate     = drone.getDisableDate() != null
            ? drone.getDisableDate().getDisableDate()
            : null;
        String disableReason      = drone.getDisableReason() != null
            ? drone.getDisableReason().toString()
            : null;

        String usageTime = drone.getTotalUsageCounter().toString();

        return new DroneDTO(
            droneModel,
            droneStatus,
            acquisitionDate,
            drone.getDroneSerialNumber().toString(),
            disableDate,
            disableReason,
            usageTime
        );
    }


    /**
     * Converts a list of Drone domain entities to a list of DroneDTOs.
     *
     * @param droneList The list of Drone domain entities to convert
     * @return A list of DroneDTO objects corresponding to the input drones
     */
    public List<DroneDTO> toDTOList(List<Drone> droneList){
        List<DroneDTO> droneDTOList = new ArrayList<>();

        for(Drone model : droneList){
            droneDTOList.add(toDTO(model));
        }

        return droneDTOList;
    }

    /**
     * Extracts the serial number from a DroneDTO.
     *
     * @param selected The DroneDTO to extract the serial number from
     * @return The drone's serial number as a string
     */
    public String getDroneSerialNumber(DroneDTO selected) {
        String serialWithPrefix = selected.droneSerialNumber();
        return serialWithPrefix.startsWith("Serial Number: ")
               ? serialWithPrefix.substring("Serial Number: ".length()) 
               : serialWithPrefix;
    }

    /**
     * Extracts the status from a DroneDTO.
     *
     * @param drone The DroneDTO to extract the status from
     * @return The drone's status as a string
     */
    public String getDroneStatus(DroneDTO drone) {
        return drone.droneStatus();
    }


    /**
     * Extracts the acquisition date from a DroneDTO.
     *
     * @param drone The DroneDTO to extract the acquisition date from
     * @return The drone's acquisition date as a string
     */
    public String getDroneAcquisitionDate(DroneDTO drone) {
        return drone.acquisitionDate().toString();
    }


    /**
     * Extracts the model name from a DroneDTO.
     *
     * @param drone The DroneDTO to extract the model name from
     * @return The drone's model name as a string
     */
    public String getDroneModel(DroneDTO drone) {
        return drone.droneModel();
    }
}
