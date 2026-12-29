package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.authz.repositories.impl.jpa.JpaAutoTxUserRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import infrastructure.Application;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.dronemodel.repositories.DroneModelRepository;

import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.RepositoryFactory;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.repositories.ShowRequestRepository;

public class JpaRepositoryFactory implements RepositoryFactory {
    @Override
    public TransactionalContext newTransactionalContext() {
        return JpaAutoTxRepository.buildTransactionalContext(Application.settings().getPersistenceUnitName(),
                Application.settings().getExtendedPersistenceProperties());
    }

    @Override
    public UserRepository users(final TransactionalContext autoTx) {
        return new JpaAutoTxUserRepository(autoTx);
    }

    @Override
    public UserRepository users() {
        return new JpaAutoTxUserRepository(Application.settings().getPersistenceUnitName(),Application.settings().getExtendedPersistenceProperties());
    }

    @Override
    public CustomerRepository customer(TransactionalContext txCtx) {
        return new JpaCustomerRepository(txCtx);
    }

    @Override
    public CustomerRepository customers() {
        return new JpaCustomerRepository(newTransactionalContext());
    }

    @Override
    public CustomerRepresentativeRepository customerRepresentatives(TransactionalContext txCtx) {
        return new JpaCustomerRepresentativeRepository(txCtx);
    }

    @Override
    public CustomerRepresentativeRepository customerRepresentatives() {
        return new JpaCustomerRepresentativeRepository(newTransactionalContext());
    }

    public FigureRepository figure(TransactionalContext tx) {
        return new JpaFigureRepository(tx);
    }

    @Override
    public FigureRepository figure() {
        return new JpaFigureRepository(newTransactionalContext());
    }

    @Override
    public DroneRepository drones() {
        return new JpaDroneRepository(newTransactionalContext());
    }

    public DroneRepository drones(TransactionalContext tx) {
        return new JpaDroneRepository(tx);
    }

    @Override
    public DroneModelRepository droneModels(){
        return new JpaDroneModelRepository(newTransactionalContext());
    }

    public DroneModelRepository droneModels(TransactionalContext tx){
        return new JpaDroneModelRepository(tx);
    }

    @Override
    public ProgrammingLanguageRepository programmingLanguages(){
        return new JpaProgrammingLanguageRepository(Application.settings().getPersistenceUnitName());
    }

    public ProgrammingLanguageRepository programmingLanguages(TransactionalContext tx){
        return new JpaProgrammingLanguageRepository(tx);
    }

    
   @Override
	public FigureCategoryRepository categories() {
		return new JpaFigureCategoryRepository(
			Application.settings().getPersistenceUnitName()
		);
	}

	@Override
	public FigureCategoryRepository categories(final TransactionalContext tx) {
		return new JpaFigureCategoryRepository(tx);
	}

    @Override
    public ShowRequestRepository showRequest() {
        return new JpaShowRequestRepository(Application.settings().getPersistenceUnitName());
    }

    @Override
    public MaintenanceTypeRepository maintenanceTypes(){
        return new JpaMaintenanceTypeRepository(newTransactionalContext());
    }
    @Override
    public MaintenanceTypeRepository maintenanceTypes(TransactionalContext tx) {
        return new JpaMaintenanceTypeRepository(tx);
    }

    @Override
    public ShowProposalRepository showProposals(){
        return new JpaShowProposalRepository(newTransactionalContext());
    }

    @Override
    public ShowProposalRepository showProposals(final TransactionalContext tx){
        return new JpaShowProposalRepository(tx);
    }
    
    @Override
    public ProposalTemplateRepository proposalTemplates() {
        return new JpaProposalTemplateRepository(newTransactionalContext());
    }
    
    @Override
    public ProposalTemplateRepository proposalTemplates(final TransactionalContext tx) {
        return new JpaProposalTemplateRepository(tx);
    }


}
