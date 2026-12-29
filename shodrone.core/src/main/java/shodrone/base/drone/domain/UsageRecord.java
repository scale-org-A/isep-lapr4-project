package shodrone.base.drone.domain;

import java.time.LocalDate;

import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

/**
 * Value Object recording one flight usage of a Drone.
 */
@Embeddable
public class UsageRecord {

    private LocalDate date;
    private UsageTime usage;

    protected UsageRecord() {
        // for JPA
    }

    public UsageRecord(final LocalDate date, final UsageTime usage) {
        Preconditions.nonNull(date, "Date cannot be null");
        Preconditions.nonNull(usage, "UsageTime cannot be null");
        this.date = date;
        this.usage = usage;
    }

    public LocalDate date() {
        return date;
    }

    public UsageTime usage() {
        return usage;
    }
}
