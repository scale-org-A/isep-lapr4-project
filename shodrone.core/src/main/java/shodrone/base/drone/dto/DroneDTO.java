package shodrone.base.drone.dto;

import java.time.LocalDate;

public record DroneDTO(
    String droneModel,
    String droneStatus,
    LocalDate acquisitionDate,
    String droneSerialNumber,
    LocalDate disableDate,
    String disableReason,
    String usageTime
) {
    @Override
    public String toString() {
        return "Serial Number: " + (droneSerialNumber != null ? droneSerialNumber : "N/A") + "\n" +
               "Model: " + (droneModel != null ? droneModel : "N/A") + "\n" +
               "Status: " + (droneStatus != null ? droneStatus : "N/A") + "\n" +
               "Acquired on: " + (acquisitionDate != null ? acquisitionDate : "N/A") + "\n" +
               "Usage Time: " + (usageTime != null ? usageTime : "0:00") + "\n" +
               "Disable Date: " + (disableDate != null ? disableDate : "N/A") + "\n" +
               "Disable Reason: " + (disableReason != null ? disableReason : "N/A");
    }
}
