package shodrone.base.showproposal.dto;

import shodrone.base.showproposal.domain.ShowProposalId;
import java.util.Date;

public class ScheduledShowDTO {

    private final String proposalId;
    private final String proposalDescription;
    private final Date requestDate;

    public ScheduledShowDTO(
                            final String proposalId,
                            final String proposalDescription,
                            final Date requestDate) {
        this.proposalId = proposalId;
        this.proposalDescription = proposalDescription;
        this.requestDate = requestDate;
    }

    public String getProposalId() {
        return proposalId;
    }

    public String getProposalDescription() {
        return proposalDescription;
    }

    public Date getRequestDate() {
        return requestDate;
    }
}
