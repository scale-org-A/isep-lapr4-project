package shodrone.base.maintenancetype.repositories;

import shodrone.base.maintenancetype.domain.MaintenanceType;

import java.util.List;

public interface MaintenanceTypeRepository {

    MaintenanceType save(MaintenanceType maintenanceType);
    List<MaintenanceType> findAllMaintenanceTypes();
    List<MaintenanceType> findAllMaintenanceTypesWithoutRecords();
    MaintenanceType findMaintenanceTypeByName(String name);

}
