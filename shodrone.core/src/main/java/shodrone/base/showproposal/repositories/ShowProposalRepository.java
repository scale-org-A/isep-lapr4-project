package shodrone.base.showproposal.repositories;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showrequest.domain.ShowRequestId;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing show proposals.
 */
public interface ShowProposalRepository {

    /**
     * Saves a show proposal to the repository.
     *
     * @param showProposal The show proposal to save
     * @return The saved show proposal
     */
    ShowProposal save(ShowProposal showProposal);


    /**
     * Finds a show proposal by its ID.
     *
     * @param id The ID of the show proposal to find
     * @return An Optional containing the found show proposal, or empty if not found
     */
    Optional<ShowProposal> findById(ShowProposalId id);

    /**
     * Finds all show proposals for a specific show request.
     *
     * @param requestId The ID of the show request
     * @return An iterable of show proposals for the specified show request
     */
    Iterable<ShowProposal> findByShowRequest(ShowRequestId requestId);


    /**
     * Finds all pending show proposals for a specific show request.
     *
     * @param requestId The ID of the show request
     * @return An iterable of pending show proposals for the specified show request
     */
    Iterable<ShowProposal> findPendingByShowRequest(ShowRequestId requestId);
    
    /**
     * Finds all accepted show proposals for a specific show request.
     *
     * @param requestId The ID of the show request
     * @return An iterable of accepted show proposals for the specified show request
     */
    Iterable<ShowProposal> findAcceptedByShowRequest(ShowRequestId requestId);

    Iterable<ShowProposal> findByCreator(SystemUser creator);

    /**
     * Finds all show proposals with a specific status.
     *
     * @param status The status to filter by
     * @return An iterable of show proposals with the specified status
     */
    Iterable<ShowProposal> findByStatus(ShowProposalStatus status);

    /**
     * Finds all show proposals in the repository.
     *
     * @return An iterable of all show proposals
     */
    Iterable<ShowProposal> findAll();

    List<ShowProposal> findNotTested();
}
