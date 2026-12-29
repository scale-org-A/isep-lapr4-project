package shodrone.base.showproposal.application.services;

import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.repositories.ShowProposalRepository;

import java.util.Map;
import java.util.Optional;

public class AddDronesToProposalService {
    private final ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();
    private final DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

    public Optional<ShowProposal> getProposalById(String proposalId) {
        return proposalRepository.findById(new ShowProposalId(proposalId));
    }
    /**
     * Gets all available drone models that can be used for creating show proposals.
     *
     * @return An iterable of available drone models
     */
    public Iterable<DroneModel> getAvailableDroneModels() {
        return droneModelRepository.findAllDroneModels();
    }

    public void saveProposal(ShowProposal proposal) {
        proposalRepository.save(proposal);
    }
}
