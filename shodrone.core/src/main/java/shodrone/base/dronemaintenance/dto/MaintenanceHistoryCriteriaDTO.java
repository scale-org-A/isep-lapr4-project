package shodrone.base.dronemaintenance.dto;

import java.time.LocalDate;
// ----
public class MaintenanceHistoryCriteriaDTO {
    private final String serialNumber;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public MaintenanceHistoryCriteriaDTO(String serialNumber,
                                         LocalDate startDate,
                                         LocalDate endDate) {
        this.serialNumber = serialNumber;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String serialNumber() {
        return serialNumber;
    }

    public LocalDate startDate() {
        return startDate;
    }

    public LocalDate endDate() {
        return endDate;
    }
}