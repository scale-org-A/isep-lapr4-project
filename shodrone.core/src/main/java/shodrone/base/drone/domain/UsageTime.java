package shodrone.base.drone.domain;

import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Value Object representing a duration HH:mm.
 */
@Embeddable
public class UsageTime {

    @Column(name = "usage_total_minutes", nullable = false)
    private final int totalMinutes;

    protected UsageTime() {
        this.totalMinutes = 0;
    }

    public UsageTime(final String hhmm) {
        this.totalMinutes = parseAndValidate(hhmm);
    }

    public UsageTime(final int totalMinutes) {
        this.totalMinutes = validateNonNegative(totalMinutes);
    }

    public int totalMinutes() {
        return totalMinutes;
    }

    public int hours() {
        return totalMinutes / 60;
    }

    public int minutes() {
        return totalMinutes % 60;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d", hours(), minutes());
    }

    private int parseAndValidate(final String hhmm) {
        Preconditions.nonNull(hhmm, "Usage time string cannot be null");
        if (!hhmm.matches("\\d{1,3}:\\d{2}")) {
            throw new IllegalArgumentException("Format must be HH:mm");
        }
        String[] p = hhmm.split(":");
        int h = Integer.parseInt(p[0]), m = Integer.parseInt(p[1]);
        Preconditions.ensure(h >= 0, "Hours cannot be negative");
        Preconditions.ensure(m >= 0 && m < 60, "Minutes must be 0-59");
        return h * 60 + m;
    }

    private int validateNonNegative(final int t) {
        Preconditions.ensure(t >= 0, "Usage time cannot be negative");
        return t;
    }
}
