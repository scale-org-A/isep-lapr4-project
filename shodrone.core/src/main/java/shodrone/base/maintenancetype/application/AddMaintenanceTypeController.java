package shodrone.base.maintenancetype.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import org.springframework.dao.DataIntegrityViolationException;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.domain.MaintenanceTypeDescription;
import shodrone.base.maintenancetype.domain.MaintenanceTypeName;
import shodrone.base.maintenancetype.domain.ResetUsageTime;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

@UseCaseController
public class AddMaintenanceTypeController {
    private final MaintenanceTypeRepository maintenanceTypeRepository;
    private final AuthorizationService authz;


    public AddMaintenanceTypeController(){
        this.maintenanceTypeRepository= PersistenceContext.repositories().maintenanceTypes();
        this.authz = AuthzRegistry.authorizationService();

    }

    public MaintenanceType createMaintenanceType(String name, String description, boolean reset){
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        return createAndSaveMaintenanceType(name,description,reset);
    }

    private MaintenanceType createAndSaveMaintenanceType(String name, String description, boolean reset){
        try{
            MaintenanceTypeName maintenanceTypeName=new MaintenanceTypeName(name);
            MaintenanceTypeDescription maintenanceTypeDescription=new MaintenanceTypeDescription(description);
            ResetUsageTime resetUsageTime=new ResetUsageTime(reset);

            MaintenanceType maintenanceType=new MaintenanceType(maintenanceTypeName,maintenanceTypeDescription,resetUsageTime);
            return maintenanceTypeRepository.save(maintenanceType);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("This maintenance type already exists.");
        }
    }

}
