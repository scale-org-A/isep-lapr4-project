package shodrone.base.persistence.impl.in_memory;

import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;

import java.util.List;

public class InMemoryMaintenanceTypeRepository implements MaintenanceTypeRepository {
    @Override
    public MaintenanceType save(MaintenanceType maintenanceType) {
        return maintenanceType;
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypes() {
        return null;
    }

    @Override
    public List<MaintenanceType> findAllMaintenanceTypesWithoutRecords() {
        return null;
    }

    @Override
    public MaintenanceType findMaintenanceTypeByName(String name) {
        return null;
    }
}
