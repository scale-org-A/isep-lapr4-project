package shodrone.base.maintenancetype.application;

import java.util.List;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;
import shodrone.base.maintenancetype.dto.MaintenanceTypeMapper;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.user_management.domain.Roles;

@UseCaseController
public class ListMaintenanceTypeController {
    private final MaintenanceTypeRepository maintenanceTypeRepository;
    private final MaintenanceTypeMapper mapper;
    private final AuthorizationService authz;


    public ListMaintenanceTypeController(){
        this.maintenanceTypeRepository= PersistenceContext.repositories().maintenanceTypes();
        this.mapper=new MaintenanceTypeMapper();
        this.authz = AuthzRegistry.authorizationService();
    }

    public List<MaintenanceTypeDTO> listMaintenanceTypes(){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return mapper.toDTOList(maintenanceTypeRepository.findAllMaintenanceTypesWithoutRecords());
    }

    public String getMaintenanceTypeName(MaintenanceTypeDTO maintenanceTypeDTO){
        return mapper.getMaintenanceTypeName(maintenanceTypeDTO);
    }

    public String getMaintenanceTypeDescription(MaintenanceTypeDTO maintenanceTypeDTO){
        return mapper.getMaintenanceTypeDescription(maintenanceTypeDTO);
    }

    public boolean getMaintenanceTypeUsage(MaintenanceTypeDTO maintenanceTypeDTO){
        return mapper.getMaintenanceTypeUsage(maintenanceTypeDTO);
    }

    /**
     * Lists all maintenance types, regardless of existing records.
     */
    public List<MaintenanceTypeDTO> listAllMaintenanceTypes(){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return mapper.toDTOList(
            maintenanceTypeRepository.findAllMaintenanceTypes()
        );
    }
}
