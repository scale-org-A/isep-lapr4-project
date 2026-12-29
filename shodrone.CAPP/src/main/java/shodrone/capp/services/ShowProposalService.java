package shodrone.capp.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.domain.repositories.TransactionalContext;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.FeedBack;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.dto.ScheduledShowDTO;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.capp.domain.ShowProposalDTO;
import shodrone.capp.domain.ShowProposalUpdateStatusDTO;
import shodrone.capp.mapper.ShowProposalMapper;

/**
 * Service class for managing show proposals in the Customer Application.
 * <p>
 * This service provides functionality to retrieve show proposals for the authenticated
 * customer representative. It interacts with various repositories to fetch the necessary
 * data and uses the ShowProposalMapper to convert domain objects to DTOs.
 * </p>
 */
@Service
@Transactional(readOnly = true)
public class ShowProposalService {

    private final ShowRequestRepository showRequestRepository;

    private final ShowProposalRepository showProposalRepository;

    private final AuthorizationService authService;

    private final CustomerRepresentativeRepository customerRepresentativeRepository;

    private final ShowProposalMapper showProposalMapper;

    /**
     * Constructor for the ShowProposalService with dependency injection.
     * <p>
     * Initializes all required repositories and services from the PersistenceContext
     * and AuthzRegistry, and injects the ShowProposalMapper with its dependencies.
     * </p>
     */
    public ShowProposalService(ShowProposalMapper showProposalMapper) {
        // Initialize repositories without shared transaction context
        // This allows Spring's @Transactional to properly manage transactions
        showProposalRepository = PersistenceContext.repositories().showProposals();
        showRequestRepository = PersistenceContext.repositories().showRequest();
        customerRepresentativeRepository = PersistenceContext.repositories().customerRepresentatives();
        authService = AuthzRegistry.authorizationService();
        this.showProposalMapper = showProposalMapper; // Injected by Spring with all dependencies
    }

    /**
     * Retrieves all show proposals for the authenticated customer representative.
     * <p>
     * This method performs the following steps:
     * <ol>
     *   <li>Gets the authenticated user from the current session</li>
     *   <li>Finds the customer representative by username</li>
     *   <li>Finds the customer associated with the representative</li>
     *   <li>Retrieves all show requests for that customer</li>
     *   <li>Fetches the show proposal for each request</li>
     *   <li>Converts the domain objects to DTOs using the ShowProposalMapper</li>
     * </ol>
     * </p>
     *
     * @return A list of ShowProposalDTO objects containing the proposal details
     * @throws IllegalStateException if no user is authenticated in the current session
     */
    @Transactional(readOnly = true)
    public List<ShowProposalDTO> getShowProposalsForCustomerRepresentative() {
        // Get the authenticated user from the current session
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
                return Collections.emptyList(); // Return empty list if user is not a customer representative
            }

            // Get all show requests for this customer
            Iterable<ShowRequest> requestsIterable = showRequestRepository.findByCustomer(representative.getCustomer().getId());
            List<ShowRequest> requests = StreamSupport.stream(requestsIterable.spliterator(), false)
                    .collect(Collectors.toList());

            if (requests.isEmpty()) {
                return Collections.emptyList(); // Return empty list if no requests exist
            }

            // Retrieve all show proposals for the show requests
            List<ShowProposal> proposals = new ArrayList<>();
            for (ShowRequest request : requests) {
                // Create a ShowRequestId object from the request ID
                // This assumes there's a ShowRequestId class with a constructor that takes a Long
                // Adjust this based on the actual domain model
                try {
                    // Get proposals for this request
                    Iterable<ShowProposal> proposalsForRequest = showProposalRepository.findByShowRequest(request.identity());

                    // Convert iterable to stream and add all proposals to our list
                    StreamSupport.stream(proposalsForRequest.spliterator(), false)
                            .forEach(proposals::add);
                } catch (Exception e) {
                    System.err.println("Error finding proposal for request " + request.identity() + ": " + e.getMessage());
                }
            }

            if (proposals.isEmpty()) {
                return Collections.emptyList(); // Return empty list if no proposals exist
            }

            // Convert domain objects to DTOs and return
            return showProposalMapper.listTolistDTO(proposals);

        } catch (Exception e) {
            // Log the error and return an empty list
            System.err.println("Error retrieving show proposals: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Transactional
    public ShowProposalDTO updateStatus(String id, boolean accept, String feedback) {
        
        // Create a new transactional context for this operation to ensure proper transaction management
        TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        ShowProposalRepository txShowProposalRepository = PersistenceContext.repositories().showProposals(txCtx);
        
        try {
            txCtx.beginTransaction();
            
            var showProposalID = new ShowProposalId(id);
            ShowProposal showProposal = txShowProposalRepository.findById(showProposalID)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Could not find Show Proposal with id: " + id));

            var feedbackObj = new FeedBack(feedback != null ? feedback : "");

            if (accept) {
                showProposal.acceptProposal(feedbackObj);
            } else {
                showProposal.rejectProposal(feedbackObj);
            }
            
            ShowProposal savedProposal = txShowProposalRepository.save(showProposal);
            txCtx.commit();
            
            return showProposalMapper.toDto(savedProposal);
            
        } catch (Exception e) {
            txCtx.rollback();
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<ShowProposalDTO> getPendingShowProposalsForCustomerRepresentative() {

        System.err.println(">> getPendingShowProposalsForCustomerRepresentative() begin");
        List<ShowProposal> all = new ArrayList<>();
        showProposalRepository
                .findByStatus(ShowProposalStatus.WAITING)
                .forEach(all::add);
        System.err.println("Total propostas no repo (WAITING): " + all.size());

        // 2) Obtém sessão e usuário autenticado
        var sessionOpt = authService.session();
        if (sessionOpt.isEmpty()) {
            System.err.println("Nenhuma sessão autenticada encontrada");
            throw new IllegalStateException("No authenticated session found");
        }
        SystemUser user = sessionOpt.get().authenticatedUser();
        System.err.println("Usuário autenticado: " + user.username());

        // 3) Busca o CustomerRepresentative a partir do e-mail
        CustomerRepresentative rep = customerRepresentativeRepository.findByEmail(user.email());
        if (rep == null) {
            System.err.println("Rep não encontrado para email: " + user.email());
            return Collections.emptyList();
        }
        System.err.println("Rep encontrado: id=" + rep.identity());

        // 4) Garante que o rep tenha um Customer associado
        if (rep.getCustomer() == null) {
            System.err.println("Rep sem cliente associado!");
            return Collections.emptyList();
        }
        System.err.println("Cliente associado: id=" + rep.getCustomer().identity());

        // 5) Filtra pelas propostas cujo ShowRequest pertence a esse Customer
        List<ShowProposalDTO> result = new ArrayList<>();
        for (ShowProposal sp : all) {
            ShowRequest req = sp.getShowRequest();
            System.err.println("→ avaliando proposta " + sp.identity() + " para request " + req.identity());
            if (req.getCustomer().sameAs(rep.getCustomer())) {
                System.err.println("   → pertence ao cliente, adicionando ao resultado");
                result.add(showProposalMapper.toDto(sp));
            }
        }

        System.err.println("Total agendados após filtro: " + result.size());
        System.err.println("<< getScheduledShowsForCustomerRepresentative() end");
        return result;
    }

    /**
     * Retrieves all accepted show proposals for the authenticated customer representative.
     * <p>
     * This method performs the following steps:
     * <ol>
     *   <li>Gets the authenticated user from the current session</li>
     *   <li>Finds the customer representative by username</li>
     *   <li>Finds the customer associated with the representative</li>
     *   <li>Retrieves all show requests for that customer</li>
     *   <li>Fetches the accepted show proposals for each request</li>
     *   <li>Converts the domain objects to DTOs using the ShowProposalMapper</li>
     * </ol>
     * </p>
     *
     * @return A list of ShowProposalDTO objects containing the accepted proposal details
     * @throws IllegalStateException if no user is authenticated in the current session
     */
    @Transactional(readOnly = true)
    public List<ShowProposalDTO> getAcceptedShowProposalsForCustomerRepresentative() {
        if (!authService.session().isPresent()) {
            throw new IllegalStateException("No authenticated session found");
        }

        var user = authService.session().get().authenticatedUser();
        if (user == null) {
            throw new IllegalStateException("No authenticated user found");
        }

        try {
            CustomerRepresentative representative = customerRepresentativeRepository.findByEmail(user.email());
            if (representative == null) {
                return Collections.emptyList();
            }
            
            Iterable<ShowRequest> requestsIterable = showRequestRepository.findByCustomer(representative.getCustomer().getId());
            List<ShowRequest> requests = StreamSupport.stream(requestsIterable.spliterator(), false)
                    .collect(Collectors.toList());

            if (requests.isEmpty()) {
                return Collections.emptyList();
            }

            List<ShowProposal> proposals = new ArrayList<>();
            for (var request : requests) {
                try {
                    // Find accepted proposals for this request
                    Iterable<ShowProposal> proposalsForRequest = showProposalRepository.findAcceptedByShowRequest(request.identity());
                    StreamSupport.stream(proposalsForRequest.spliterator(), false)
                            .forEach(proposals::add);
                } catch (Exception e) {
                    System.err.println("Error finding accepted proposals for request " + request.identity() + ": " + e.getMessage());
                }
            }
            
            if (proposals.isEmpty()) {
                return Collections.emptyList();
            }
            
            return showProposalMapper.listTolistDTO(proposals);

        } catch (Exception e) {
            System.err.println("Error retrieving accepted show proposals: " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Transactional(readOnly = true)
    public Optional<ShowProposalDTO> getShowProposalById(String id) {
        var showProposalID = new ShowProposalId(id);
        return showProposalRepository.findById(showProposalID)
                .map(showProposalMapper::toDto)
                .or(Optional::empty);
    }

    @Transactional(readOnly = true)
    public List<ScheduledShowDTO> getScheduledShowsForCustomerRepresentative() {
        // 1) Materializa todas as propostas ACCEPTEDBYCUSTOMER antes de qualquer outra consulta
        System.err.println(">> getScheduledShowsForCustomerRepresentative() begin");
        List<ShowProposal> all = new ArrayList<>();
        showProposalRepository
            .findByStatus(ShowProposalStatus.ACCEPTED)
            .forEach(all::add);
        System.err.println("Total propostas no repo (ACCEPTED): " + all.size());

        // 2) Obtém sessão e usuário autenticado
        var sessionOpt = authService.session();
        if (sessionOpt.isEmpty()) {
            System.err.println("Nenhuma sessão autenticada encontrada");
            throw new IllegalStateException("No authenticated session found");
        }
        SystemUser user = sessionOpt.get().authenticatedUser();
        System.err.println("Usuário autenticado: " + user.username());

        // 3) Busca o CustomerRepresentative a partir do e-mail
        CustomerRepresentative rep = customerRepresentativeRepository.findByEmail(user.email());
        if (rep == null) {
            System.err.println("Rep não encontrado para email: " + user.email());
            return Collections.emptyList();
        }
        System.err.println("Rep encontrado: id=" + rep.identity());

        // 4) Garante que o rep tenha um Customer associado
        if (rep.getCustomer() == null) {
            System.err.println("Rep sem cliente associado!");
            return Collections.emptyList();
        }
        System.err.println("Cliente associado: id=" + rep.getCustomer().identity());

        // 5) Filtra pelas propostas cujo ShowRequest pertence a esse Customer
        List<ScheduledShowDTO> result = new ArrayList<>();
        for (ShowProposal sp : all) {
            ShowRequest req = sp.getShowRequest();
            System.err.println("→ avaliando proposta " + sp.identity() + " para request " + req.identity());
            if (req.getCustomer().sameAs(rep.getCustomer())) {
                System.err.println("   → pertence ao cliente, adicionando ao resultado");
                result.add(new ScheduledShowDTO(
                    sp.getId().toString(),
                    sp.getDescription().getDescription(),
                    req.getDate().getDate()
                ));
            }
        }

        System.err.println("Total agendados após filtro: " + result.size());
        System.err.println("<< getScheduledShowsForCustomerRepresentative() end");
        return result;
    }
}
