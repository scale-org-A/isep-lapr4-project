package shodrone.base.showproposal.application.controller;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.application.services.VideoUploadService;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.user_management.domain.Roles;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Controller for adding videos to show proposals.
 * 
 * This controller implements functionality for retrieving available proposals
 * and uploading videos to them.
 */
public class AddVideoToProposalController {
    private final AuthorizationService authService;
    private final VideoUploadService videoService;
    private final TransactionalContext txCtx;
    private final ShowProposalRepository showProposalRepository;

    /**
     * Constructs a new AddVideoToProposalController with the required repositories and services.
     * The repositories are obtained from the PersistenceContext.
     */
    public AddVideoToProposalController() {
        this.authService = AuthzRegistry.authorizationService();
        this.videoService = new VideoUploadService();
        this.txCtx = PersistenceContext.repositories().newTransactionalContext();
        this.showProposalRepository = PersistenceContext.repositories().showProposals(txCtx);
    }

    /**
     * Gets all available proposals that are in DRAFT status.
     *
     * @return A list of available proposals
     */
    public List<ShowProposal> getAvailableProposals() {
        // Ensure the user has the CRM Collaborator role
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        
        // Use a fresh transaction context to ensure we see the latest committed data
        TransactionalContext freshTxCtx = PersistenceContext.repositories().newTransactionalContext();
        ShowProposalRepository freshRepository = PersistenceContext.repositories().showProposals(freshTxCtx);
        
        freshTxCtx.beginTransaction();
        try {
            // Debug: First get all proposals to see what's in the database
            Iterable<ShowProposal> allProposals = freshRepository.findAll();
            System.out.println("DEBUG: All proposals in database:");
            allProposals.forEach(p -> System.out.println("  - " + p.getId() + " (Status: " + p.getStatus() + ")"));
            
            // Get all proposals in DRAFT status with a fresh repository context
            Iterable<ShowProposal> proposals = freshRepository.findByStatus(ShowProposalStatus.DRAFT);
            
            // Convert to list and add debug info
            List<ShowProposal> proposalList = new ArrayList<>();
            proposals.forEach(proposalList::add);
            
            System.out.println("DEBUG: Found " + proposalList.size() + " proposals in DRAFT status");
            
            freshTxCtx.commit();
            return proposalList;
        } catch (Exception e) {
            freshTxCtx.rollback();
            System.err.println("DEBUG: Error in getAvailableProposals: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error retrieving available proposals: " + e.getMessage(), e);
        }
    }

    /**
     * Uploads a video file to a specific proposal.
     *
     * @param proposalId The ID of the proposal to add the video to
     * @param videoFile The video file to upload
     * @param description A description of the video
     * @return The updated proposal with the video added
     * @throws IllegalArgumentException if the proposal doesn't exist or the video is invalid
     * @throws IOException if there was an error saving the video file
     */
    public ShowProposal uploadVideo(String proposalId, File videoFile, String description) 
            throws IllegalArgumentException, IOException {
        // Ensure the user has the CRM Collaborator role
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        
        // Upload the video file first (before starting transaction)
        String filePath = videoService.uploadVideoFile(videoFile);
        
        txCtx.beginTransaction();
        try {
            // Find the proposal
            Optional<ShowProposal> optionalProposal = showProposalRepository.findById(new ShowProposalId(proposalId));
            if (optionalProposal.isEmpty()) {
                throw new IllegalArgumentException("Proposal with ID " + proposalId + " does not exist.");
            }
            
            ShowProposal proposal = optionalProposal.get();
            
            // Update the proposal with the video information
            proposal.editProposalVideo(filePath, description);
            
            // Save and return the updated proposal
            ShowProposal savedProposal = showProposalRepository.save(proposal);
            
            txCtx.commit();
            return savedProposal;
        } catch (Exception e) {
            txCtx.rollback();
            throw new RuntimeException("Error uploading video to proposal: " + e.getMessage(), e);
        }
    }
}
