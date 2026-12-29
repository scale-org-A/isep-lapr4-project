package shodrone.base.persistence.impl.in_memory;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequestId;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class InMemoryShowProposalsRepository implements ShowProposalRepository {
    @Override
    public ShowProposal save(ShowProposal showProposal) {
        return null;
    }

    @Override
    public Optional<ShowProposal> findById(ShowProposalId id) {
        return Optional.empty();
    }

    @Override
    public Iterable<ShowProposal> findByShowRequest(ShowRequestId requestId) {
        return null;
    }

    @Override
    public Iterable<ShowProposal> findPendingByShowRequest(ShowRequestId requestId) {
        return null;
    }

    @Override
    public Iterable<ShowProposal> findAcceptedByShowRequest(ShowRequestId requestId) {
        return null;
    }

    @Override
    public Iterable<ShowProposal> findByCreator(SystemUser creator) {
        return Collections.emptyList();
    }

    @Override
    public Iterable<ShowProposal> findByStatus(ShowProposalStatus status) {
        return null;
    }

    @Override
    public Iterable<ShowProposal> findAll() {
        return null;
    }

    @Override
    public List<ShowProposal> findNotTested() {
        return List.of();
    }
}
