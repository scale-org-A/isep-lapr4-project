package shodrone.capp.services;

import java.util.Optional;
import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.capp.domain.ShowProposalDTO;
import shodrone.capp.mapper.ShowProposalMapper;
import shodrone.base.customer.repositories.CustomerRepository;

/**
 * Service class for retrieving show information for customers.
 * Implements US373 - Get Show Info functionality.
 * 
 * This service provides functionality to retrieve detailed show information
 * for authenticated customers while enforcing proper access control.
 * 
 * Uses EAPLI's transaction management instead of Spring's @Transactional
 * to maintain compatibility with EAPLI framework repositories.
 */
@Service
public class ShowInfoService {

    private final ShowProposalRepository showProposalRepository;
    private final AuthorizationService authService;
    private final CustomerRepresentativeRepository customerRepresentativeRepository;
    private final CustomerRepository customerRepository;
    private final ShowRequestRepository showRequestRepository;
    private final ShowProposalMapper showProposalMapper;

    /**
     * Constructor using EAPLI framework pattern with proper transaction management.
     * The ShowProposalMapper is injected by Spring to ensure VideoService dependency is properly wired.
     */
    public ShowInfoService(ShowProposalMapper showProposalMapper) {
        // Use EAPLI's PersistenceContext which handles transactions properly
        this.showProposalRepository = PersistenceContext.repositories().showProposals();
        this.customerRepresentativeRepository = PersistenceContext.repositories().customerRepresentatives();
        this.customerRepository = PersistenceContext.repositories().customers();
        this.showRequestRepository = PersistenceContext.repositories().showRequest();
        this.authService = AuthzRegistry.authorizationService();
        this.showProposalMapper = showProposalMapper; // Injected by Spring with all dependencies
    }

    /**
     * Retrieves detailed information about a specific show proposal.
     * 
     * This method ensures that only authenticated customer representatives
     * can access show proposals that belong to their customer.
     * 
     * ID Flow: Frontend sends ID from sp.getId().toString() format -> 
     * ShowInfoResource -> ShowInfoService -> ShowProposalId(proposalId) -> Repository lookup
     * 
     * @param proposalId The ID of the show proposal to retrieve (in sp.getId().toString() format)
     * @return Optional containing the ShowProposalDTO if found and accessible, empty otherwise
     * @throws IllegalStateException if no authenticated session is found
     * @throws SecurityException if the user tries to access a proposal they don't own
     */
    public Optional<ShowProposalDTO> getShowInfo(String proposalId) {
        // Log the received proposal ID for debugging
        System.out.println("ShowInfoService: Processing proposal ID: " + proposalId);
        
        // Check if user is authenticated
        if (!authService.session().isPresent()) {
            throw new IllegalStateException("No authenticated session found");
        }

        SystemUser user = authService.session().get().authenticatedUser();
        if (user == null) {
            throw new IllegalStateException("No authenticated user found");
        }

        try {
            // Find the customer representative associated with the authenticated user
            CustomerRepresentative representative = customerRepresentativeRepository.findByEmail(user.email());
            if (representative == null) {
                return Optional.empty(); // User is not a customer representative
            }

            // Find the show proposal by ID - ID comes from sp.getId().toString() format
            ShowProposalId id = new ShowProposalId(proposalId);
            System.out.println("ShowInfoService: Created ShowProposalId: " + id.toString());
            
            // Use a different repository method that might handle transactions better
            ShowProposal proposal = null;
            try {
                // Try to get all proposals and filter manually to avoid transaction issues
                Iterable<ShowProposal> allProposals = showProposalRepository.findAll();
                for (ShowProposal sp : allProposals) {
                    if (sp.getId().equals(id)) {
                        proposal = sp;
                        break;
                    }
                }
            } catch (Exception e) {
                System.err.println("Error using findAll approach: " + e.getMessage());
                // Fallback to direct findById
                Optional<ShowProposal> proposalOpt = showProposalRepository.findById(id);
                if (proposalOpt.isPresent()) {
                    proposal = proposalOpt.get();
                }
            }
            
            if (proposal == null) {
                return Optional.empty(); // Proposal not found
            }

            // Verify that the proposal belongs to the customer of the authenticated representative
            ShowRequest showRequest = proposal.getShowRequest();
            if (!showRequest.getCustomer().getId().equals(representative.getCustomer().getId())) {
                throw new SecurityException("Access denied: You can only view your own show proposals");
            }

            // Convert to DTO and return
            ShowProposalDTO dto = showProposalMapper.toDto(proposal);
            return Optional.of(dto);

        } catch (SecurityException e) {
            // Re-throw security exceptions
            throw e;
        } catch (Exception e) {
            // Log the error and return empty optional for other exceptions
            System.err.println("Error retrieving show info for proposal " + proposalId + ": " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * Checks if the authenticated user has access to a specific show proposal.
     * 
     * @param proposalId The ID of the show proposal to check
     * @return true if the user has access, false otherwise
     */
    public boolean hasAccessToProposal(String proposalId) {
        try {
            return getShowInfo(proposalId).isPresent();
        } catch (SecurityException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
