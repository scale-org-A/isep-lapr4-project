package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.domain.TestStatus;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequestId;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * JPA implementation of the ShowProposalRepository.
 */
public class JpaShowProposalRepository extends JpaAutoTxRepository<ShowProposal, ShowProposalId, String> implements ShowProposalRepository {


    /**
     * Constructs a new JpaShowProposalRepository with the specified transaction context.
     *
     * @param tx The transaction context to use
     */
    public JpaShowProposalRepository(TransactionalContext tx) {
      super(tx, "id");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ShowProposal save(ShowProposal entity) {
        return super.save(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<ShowProposal> findById(ShowProposalId id) {
        return super.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Iterable<ShowProposal> findByShowRequest(ShowRequestId requestId) {
        try {
            final var query = entityManager().createQuery(
                    "SELECT DISTINCT sp FROM ShowProposal sp " +
                    "LEFT JOIN FETCH sp.showRequest " +
                    "WHERE sp.showRequest.requestId = :requestId ", ShowProposal.class);
            query.setParameter("requestId",requestId);
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error in findByShowRequest: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public Iterable<ShowProposal> findPendingByShowRequest(ShowRequestId requestId) {
        try {
            final var query = entityManager().createQuery(
                    "SELECT DISTINCT sp FROM ShowProposal sp " +
                    "LEFT JOIN FETCH sp.showRequest " +
                    "WHERE sp.showRequest.requestId = :requestId " +
                    "AND sp.status = :status"
                    , ShowProposal.class
            );
            query.setParameter("requestId", requestId);
            query.setParameter("status", ShowProposalStatus.WAITING);
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error in findPendingByShowRequest: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
    
    @Override
    public Iterable<ShowProposal> findAcceptedByShowRequest(ShowRequestId requestId) {
        try {
            final var query = entityManager().createQuery(
                    "SELECT DISTINCT sp FROM ShowProposal sp " +
                    "LEFT JOIN FETCH sp.showRequest " +
                    "WHERE sp.showRequest.requestId = :requestId " +
                    "AND sp.status = :status"
                    , ShowProposal.class
            );
            query.setParameter("requestId", requestId);
            query.setParameter("status", ShowProposalStatus.ACCEPTED);
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error in findAcceptedByShowRequest: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Iterable<ShowProposal> findByCreator(SystemUser creator) {
        // In a real implementation, this would query the database
        // For now, we return an empty list
        return Collections.emptyList();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Iterable<ShowProposal> findByStatus(ShowProposalStatus status) {
        try {
            // Use JPQL query with proper JOIN FETCH to avoid lazy loading issues
            final var query = entityManager().createQuery(
                    "SELECT DISTINCT sp FROM ShowProposal sp " +
                    "LEFT JOIN FETCH sp.showRequest " +
                    "WHERE sp.status = :status",
                    ShowProposal.class
            );
            query.setParameter("status", status);
            
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error in findByStatus: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Iterable<ShowProposal> findAll() {
        final var query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp",
                ShowProposal.class
        );
        return query.getResultList();
    }

    @Override
    public List<ShowProposal> findNotTested() {
        final var query = entityManager().createQuery(
                "SELECT sp FROM ShowProposal sp " +
                        "WHERE sp.testStatus = :notTested" +
                        " OR sp.testStatus = :failed " +
                        "AND sp.status = :status",
                ShowProposal.class
        );
        query.setParameter("notTested", TestStatus.NOT_TESTED);
        query.setParameter("failed", TestStatus.TESTED_FAILED);
        query.setParameter("status", ShowProposalStatus.DRAFT);
        return query.getResultList();
    }
}
