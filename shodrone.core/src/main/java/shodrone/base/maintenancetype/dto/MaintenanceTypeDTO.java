package shodrone.base.maintenancetype.dto;

public record MaintenanceTypeDTO (
        String maintenanceTypeName,
        String maintenanceTypeDescription,
        boolean resetUsageTime){
    @Override
    public String toString() {
        return "Maintenance Type Name: " + maintenanceTypeName + "\n" +
                "Maintenance Type Description: " + maintenanceTypeDescription + "\n" +
                "Needs to reset the usage time? " + maintenanceTypeDescription;
    }
}
