package shodrone.base.showproposal.application;

import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.figure.domain.Description;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.showproposal.domain.*;
import shodrone.base.showrequest.domain.ShowRequest;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Builder for creating ShowProposal objects.
 * 
 * This builder follows the builder pattern to facilitate the creation of complex ShowProposal objects
 * with many attributes, making the code more readable and maintainable.
 */
public class ShowProposalBuilder {
    private ShowProposalId id;
    private ShowRequest showRequest;
    private ProposalTemplate template;
    private DroneModels droneModels;
    private Integer totalDrones;
    private Description description;
    private LocalDate creationDate;
    private ShowProposalStatus status;
    private SystemUser creator;
    private Insurance insuranceAmount;
    private String videoPath;

    /**
     * Creates a new ShowProposalBuilder with a new ShowProposalId.
     */
    public ShowProposalBuilder() {
        this.id = new ShowProposalId();
    }

    /**
     * Sets the show request for this proposal.
     *
     * @param showRequest The show request this proposal is responding to
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withShowRequest(ShowRequest showRequest) {
        this.showRequest = Objects.requireNonNull(showRequest, "Show request cannot be null");
        return this;
    }

    /**
     * Sets the template for this proposal.
     *
     * @param template The template to use for this proposal
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withTemplate(ProposalTemplate template) {
        this.template = Objects.requireNonNull(template, "Template cannot be null");
        return this;
    }

    /**
     * Sets the drone model for this proposal.
     *
     * @param droneModels The drone model to use for this proposal
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withDroneModels(DroneModels droneModels) {
        this.droneModels = Objects.requireNonNull(droneModels, "Drone model cannot be null");
        return this;
    }

    /**
     * Sets the total number of drones for this proposal.
     *
     * @param totalDrones The total number of drones
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withTotalDrones(int totalDrones) {
        if (totalDrones <= 0) {
            throw new IllegalArgumentException("Total drones must be greater than zero");
        }
        this.totalDrones = totalDrones;
        return this;
    }

    /**
     * Sets the description for this proposal.
     *
     * @param description The description of the proposal
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (description.length() > 1000) {
            throw new IllegalArgumentException("Description cannot exceed 1000 characters");
        }
        this.description = new Description(description);
        return this;
    }

    /**
     * Sets the creation date for this proposal.
     *
     * @param creationDate The date when this proposal was created
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withCreationDate(LocalDate creationDate) {
        this.creationDate = Objects.requireNonNull(creationDate, "Creation date cannot be null");
        return this;
    }

    /**
     * Sets the status for this proposal.
     *
     * @param status The status of the proposal
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withStatus(ShowProposalStatus status) {
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        return this;
    }

    /**
     * Sets the creator for this proposal.
     *
     * @param creator The user who created this proposal
     * @return This builder instance for method chaining
     */
    public ShowProposalBuilder withCreator(SystemUser creator) {
        this.creator = Objects.requireNonNull(creator, "Creator cannot be null");
        return this;
    }

    public ShowProposalBuilder withInsuranceAmount(Insurance insuranceAmount) {
        this.insuranceAmount = Objects.requireNonNull(insuranceAmount, "Insurance cannot be null");
        return this;
    }

    public ShowProposalBuilder withVideo(String video) {
        this.videoPath = Objects.requireNonNull(video, "video cannot be null");
        return this;
    }



    /**
     * Builds and returns a new ShowProposal with the attributes set in this builder.
     *
     * @return A new ShowProposal instance
     * @throws IllegalStateException if any required attribute is missing
     */
    public ShowProposal build() {
        validateRequiredAttributes();
        
        return new ShowProposal(
                id,
                showRequest,
                template,
                droneModels,
                description,
                creationDate,
                status,
                creator,
                insuranceAmount,
                videoPath
        );
    }

    private void validateRequiredAttributes() {
        if (showRequest == null) {
            throw new IllegalStateException("Show request must be set");
        }
        if (template == null) {
            throw new IllegalStateException("Template must be set");
        }
        if (droneModels == null) {
            throw new IllegalStateException("Drone model must be set");
        }
        if (totalDrones == null) {
            throw new IllegalStateException("Total drones must be set");
        }
        if (description == null) {
            throw new IllegalStateException("Description must be set");
        }
        if (creationDate == null) {
            throw new IllegalStateException("Creation date must be set");
        }
        if (status == null) {
            throw new IllegalStateException("Status must be set");
        }
        if (creator == null) {
            throw new IllegalStateException("Creator must be set");
        }
    }
}
