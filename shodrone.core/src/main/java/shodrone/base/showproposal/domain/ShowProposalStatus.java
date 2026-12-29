package shodrone.base.showproposal.domain;

/**
 * Enumeration representing the possible statuses of a show proposal.
 */
public enum ShowProposalStatus {
    /**
     * The proposal is in draft state and not yet submitted to the customer.
     */
    DRAFT,

    /**
     * The proposal has been submitted to the customer and is awaiting their response.
     */
    WAITING,

    /**
     * The proposal has been accepted by the customer.
     */
    ACCEPTEDBYCUSTOMER,

    /**
     * The proposal has been accepted by the CRM.
     */
    ACCEPTED,


    REJECTEDBYCUSTOMER,

    /**
     * The proposal has been rejected by the customer.
     */
    REJECTED,

    /**
     * The proposal has been canceled.
     */
    CANCELED;

    public static ShowProposalStatus fromString(String status) {
        return switch (status.toLowerCase()) {
            case "draft" -> DRAFT;
            case "waiting accept" -> WAITING;
            case "accepted by customer" -> ACCEPTEDBYCUSTOMER;
            case "accepted" -> ACCEPTED;
            case "rejected by customer" -> REJECTEDBYCUSTOMER;
            case "rejected" -> REJECTED;
            case "canceled" -> CANCELED;
            default -> null;
        };
    }
}
