package shodrone.base.showproposal.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.PostLoad;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Version;
import lombok.Getter;
import shodrone.base.figure.domain.Description;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.showrequest.domain.ShowRequest;

/**
 * Represents a proposal for a drone show in response to a customer's show request.
 * A show proposal includes details about the proposed show, such as the template to be used,
 * the number of drones, and a description.
 */
@Entity
@Table(name = "show_proposals")
public class ShowProposal implements AggregateRoot<ShowProposalId> {
    @Version
    private Long version; // Let Hibernate manage versioning automatically
    
    @Id
    @Getter
    private ShowProposalId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_request_id", nullable = false)
    @Getter
    private ShowRequest showRequest;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "template_id", nullable = false)
    @Getter
    private ProposalTemplate template;

    @Embedded
    @Getter
    private DroneModels droneModels;
    
    @Column(length = 1000, nullable = false)
    @Getter
    private Description description;
    
    @Column(name = "creation_date", nullable = false)
    @Temporal(TemporalType.DATE)
    @Getter
    private LocalDate creationDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Getter
    private ShowProposalStatus status;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    @Getter
    private SystemUser creator;
    
    @Column(name = "video_path")
    @Getter
    private String videoPath;
    
    @Column(name = "video_description", length = 500)
    @Getter
    private String videoDescription;

    @Embedded
    private FeedBack feedBack;

    @Embedded
    @Getter
    private Insurance insurance;

    @Embedded
    @Getter
    private ProposalDocument document;

    @Getter
    @Enumerated(EnumType.STRING)
    private TestStatus testStatus;


    @OneToMany(
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @JoinColumn(name = "show_proposal_id")     // FK na tabela FIGURE_SEQUENCE
    @OrderColumn(name = "position_index")
    private List<FigureSP> figureSequence = new ArrayList<>();

    
    /**
     * Protected constructor for ORM
     */
    protected ShowProposal() {
        // Required by ORM
    }

    /**
     * Constructs a new ShowProposal with the specified attributes.
     *
     * @param id The unique identifier for this proposal
     * @param showRequest The show request this proposal is responding to
     * @param template The template used for this proposal
     * @param droneModels The drone model to be used in the show
     * @param description A description of the proposal
     * @param creationDate The date when this proposal was created
     * @param status The current status of the proposal
     * @param creator The user who created this proposal
     */
    public ShowProposal(ShowProposalId id, ShowRequest showRequest, ProposalTemplate template,
                        DroneModels droneModels, Description description,
                        LocalDate creationDate, ShowProposalStatus status, SystemUser creator, Insurance insurance) {
        validateDescription(description);
        
        this.id = Objects.requireNonNull(id, "Proposal ID cannot be null");
        this.showRequest = Objects.requireNonNull(showRequest, "Show request cannot be null");
        this.template = Objects.requireNonNull(template, "Template cannot be null");
        this.droneModels = Objects.requireNonNull(droneModels, "Drone models cannot be null");
        this.description = description;
        this.creationDate = Objects.requireNonNull(creationDate, "Creation date cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.creator = Objects.requireNonNull(creator, "Creator cannot be null");
        this.videoPath = null;
        this.videoDescription = null;
        this.feedBack = new FeedBack();
        this.insurance =insurance;
        this.document = null;
        this.testStatus = TestStatus.NOT_TESTED;
    }

    public ShowProposal(ShowProposalId id, ShowRequest showRequest, ProposalTemplate template,
                        DroneModels droneModels, Description description,
                        LocalDate creationDate, ShowProposalStatus status, SystemUser creator, Insurance insurance, String videoPath) {
        validateDescription(description);

        this.id = Objects.requireNonNull(id, "Proposal ID cannot be null");
        this.showRequest = Objects.requireNonNull(showRequest, "Show request cannot be null");
        this.template = Objects.requireNonNull(template, "Template cannot be null");
        this.droneModels = Objects.requireNonNull(droneModels, "Drone models cannot be null");
        this.description = description;
        this.creationDate = Objects.requireNonNull(creationDate, "Creation date cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.creator = Objects.requireNonNull(creator, "Creator cannot be null");
        this.videoPath = null;
        this.videoDescription = null;
        this.feedBack = new FeedBack();
        this.insurance =insurance;
        this.document = null;
        this.testStatus = TestStatus.NOT_TESTED;
        this.videoPath = videoPath;
    }

    public void addDrones(DroneModels droneModels) {
        if (droneModels == null || droneModels.getTotalQuantity() <= 0) {
            throw new IllegalArgumentException("Drone models cannot be null or empty");
        }
        this.droneModels = droneModels;
    }
    public boolean isAcceptedByCRM() {
        return this.status == ShowProposalStatus.ACCEPTED;
    }

    public boolean crmAcceptProposal() {
        if (this.status != ShowProposalStatus.ACCEPTEDBYCUSTOMER) {
            return false; // Not accepted by Customer yet
        }
        this.status = ShowProposalStatus.ACCEPTED;
        return true;
    }

    public void acceptProposal(FeedBack feedBack) {
        this.status = ShowProposalStatus.ACCEPTEDBYCUSTOMER;
        if (!StringUtils.isBlank(feedBack.getFeedback())) {
            this.feedBack = feedBack;
        }
    }

    public void acceptTest() {
        this.testStatus = TestStatus.TESTED_SUCCESSFUL;
    }

    public void rejectTest() {
        this.testStatus = TestStatus.TESTED_FAILED;
    }

    public void rejectProposal(FeedBack feedBack) {
        this.status = ShowProposalStatus.REJECTEDBYCUSTOMER;
        if (!StringUtils.isBlank(feedBack.getFeedback())) {
            this.feedBack = feedBack;
        }
    }

    private void validateDescription(Description description) {
        if (description == null || description.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (description.getDescription().length() > 1000) {
            throw new IllegalArgumentException("Description cannot exceed 1000 characters");
        }
    }

    /**
     * Updates the status of this proposal.
     *
     * @param newStatus The new status to set
     */
    public void updateStatus(ShowProposalStatus newStatus) {
        this.status = Objects.requireNonNull(newStatus, "Status cannot be null");
    }

    /**
     * Adds or updates a video for this proposal.
     *
     * @param videoPath The path to the uploaded video file
     * @param videoDescription A description of the video
     * @throws IllegalArgumentException if the video path or description is invalid
     */
    public void editProposalVideo(String videoPath, String videoDescription) {
        validateVideoPath(videoPath);
        validateVideoDescription(videoDescription);
        
        this.videoPath = videoPath;
        this.videoDescription = videoDescription;
    }

    private void validateVideoPath(String videoPath) {
        if (videoPath == null || videoPath.trim().isEmpty()) {
            throw new IllegalArgumentException("Video path cannot be null or empty");
        }
    }

    private void validateVideoDescription(String videoDescription) {
        if (videoDescription == null || videoDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Video description cannot be null or empty");
        }
        if (videoDescription.length() > 500) {
            throw new IllegalArgumentException("Video description cannot exceed 500 characters");
        }
    }

    public void saveDocument(ProposalDocument proposalDocument) {
        this.document = proposalDocument;
    }


    public void addFigureAtPosition(final FigureSP fs, final int position) {
        if (position < 0 || position > figureSequence.size()) {
            throw new IllegalArgumentException("Invalid position");
        }
        if ((position > 0 &&
             figureSequence.get(position - 1).getFigure().equals(fs.getFigure())) ||
            (position < figureSequence.size() &&
             figureSequence.get(position).getFigure().equals(fs.getFigure()))) {
            throw new IllegalArgumentException("Cannot add same figure consecutively");
        }
        figureSequence.add(position, fs);
    }

    public List<FigureSP> figureSequence() {
        return figureSequence;
    }

    /**
     * JPA lifecycle callback to ensure version field is initialized for entities loaded from database
     */
    @PostLoad
    private void initializeVersion() {
        if (this.version == null) {
            this.version = 0L;
        }
    }

    public boolean hasVideo() {
        return videoPath != null && !videoPath.trim().isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowProposal that = (ShowProposal) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposal)) {
            return false;
        }
        
        final ShowProposal that = (ShowProposal) other;
        return this.equals(that);
    }
    
    @Override
    public ShowProposalId identity() {
        return this.id;
    }

    @Override
    public String toString() {
        return "ShowProposal{" +
                "id=" + id +
                ", showRequest=" + showRequest.identity() +
                ", template=" + template.identity() +
                ", droneModels=" + droneModels +
                ", totalDrones=" + droneModels.getTotalQuantity() +
                ", status=" + status +
                ", creationDate=" + creationDate +
                ", hasVideo=" + hasVideo() +
                '}';
    }
}
