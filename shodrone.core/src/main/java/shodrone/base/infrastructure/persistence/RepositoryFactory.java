package shodrone.base.infrastructure.persistence;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.repositories.ShowRequestRepository;

public interface RepositoryFactory {

    TransactionalContext newTransactionalContext();


    /**
     * @param autoTx the transactional context to enrol
     * @return
     */
    UserRepository users(TransactionalContext autoTx);

    /**
     * repository will be created in auto transaction mode
     *
     * @return
     */
    UserRepository users();

    CustomerRepository customer(TransactionalContext txCtx);

    CustomerRepository customers();

    CustomerRepresentativeRepository customerRepresentatives();

    CustomerRepresentativeRepository customerRepresentatives(TransactionalContext txCtx);

    DroneModelRepository droneModels();

    ProgrammingLanguageRepository programmingLanguages();

    FigureRepository figure();

    DroneRepository drones();

    DroneRepository drones(TransactionalContext txCtx);

    FigureCategoryRepository categories();

    FigureCategoryRepository categories(TransactionalContext autoTx);

    ShowRequestRepository showRequest();

    MaintenanceTypeRepository maintenanceTypes();

    MaintenanceTypeRepository maintenanceTypes(TransactionalContext txCtx);

    ShowProposalRepository showProposals();

    ShowProposalRepository showProposals(TransactionalContext txCtx);
    
    ProposalTemplateRepository proposalTemplates();
    
    ProposalTemplateRepository proposalTemplates(TransactionalContext txCtx);

}