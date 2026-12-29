package shodrone.base.maintenancetype.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;
import shodrone.base.maintenancetype.dto.MaintenanceTypeMapper;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

import java.util.List;

@UseCaseController
public class EditMaintenanceTypeController {
    private final MaintenanceTypeRepository maintenanceTypeRepository;
    private final MaintenanceTypeMapper mapper;
    private final AuthorizationService authz;

    public EditMaintenanceTypeController(){
        this.maintenanceTypeRepository= PersistenceContext.repositories().maintenanceTypes();
        this.mapper=new MaintenanceTypeMapper();
        this.authz = AuthzRegistry.authorizationService();
    }

    public MaintenanceType editAndSaveMaintenanceTypeDescription(MaintenanceTypeDTO maintenanceTypeDTO, String newDescription){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);

        MaintenanceType maintenanceType=maintenanceTypeRepository.findMaintenanceTypeByName(maintenanceTypeDTO.maintenanceTypeName());
        maintenanceType.editMaintenanceTypeDescription(newDescription);
        return maintenanceTypeRepository.save(maintenanceType);
    }

    public MaintenanceType editAndSaveMaintenanceTypeUsage(MaintenanceTypeDTO maintenanceTypeDTO, boolean newReset){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);

        MaintenanceType maintenanceType=maintenanceTypeRepository.findMaintenanceTypeByName(maintenanceTypeDTO.maintenanceTypeName());
        maintenanceType.editResetUsageTime(newReset);
        return maintenanceTypeRepository.save(maintenanceType);
    }

    public List<MaintenanceTypeDTO> listMaintenanceType(){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return mapper.toDTOList(maintenanceTypeRepository.findAllMaintenanceTypesWithoutRecords());
    }
}
