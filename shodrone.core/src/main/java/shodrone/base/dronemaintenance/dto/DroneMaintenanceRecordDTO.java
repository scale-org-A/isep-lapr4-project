package shodrone.base.dronemaintenance.dto;

import java.time.LocalDate;

public class DroneMaintenanceRecordDTO {

    private final LocalDate date;
    private final String description;
    private final String maintenanceType;

    public DroneMaintenanceRecordDTO(
        final LocalDate date, final String description, final String maintenanceType) {

        this.date = date;
        this.description = description;
        this.maintenanceType = maintenanceType;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getMaintenanceType() {
        return maintenanceType;
    }
}
