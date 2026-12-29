package shodrone.base.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import shodrone.base.figure.domain.FigureCode;

import java.util.Objects;
import java.util.UUID;

/**
 * Value object representing a unique identifier for a show proposal.
 */
@Embeddable
public class ShowProposalId implements ValueObject, Comparable<ShowProposalId> {
    private final String id;

    /**
     * Creates a new ShowProposalId with a randomly generated UUID.
     */
    public ShowProposalId() {
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Creates a ShowProposalId with the specified id value.
     *
     * @param id The string representation of the id
     * @throws IllegalArgumentException if the id is null or empty
     */
    public ShowProposalId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Show proposal ID cannot be null or empty");
        }
        this.id = id;
    }

    /**
     * Returns the string representation of this id.
     *
     * @return The id as a string
     */
    public String toString() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowProposalId that = (ShowProposalId) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    /**
     * Returns the string value of this ID.
     *
     * @return The ID value as a string
     */
    public String getValue() {
        return id;
    }

    public static ShowProposalId valueOf(final String code) {
        return new ShowProposalId(code);
    }

    
    @Override
    public int compareTo(ShowProposalId other) {
        return this.id.compareTo(other.id);
    }
}
