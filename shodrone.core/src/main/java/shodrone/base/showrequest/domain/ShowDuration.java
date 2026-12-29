package shodrone.base.showrequest.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import eapli.framework.validations.Preconditions;

import java.util.regex.Pattern;


@Embeddable
public class ShowDuration implements ValueObject {
    private double duration = 0;
    private ShowDurationUnit unit = ShowDurationUnit.SECONDS;

    protected ShowDuration() {}

    public enum ShowDurationUnit {
        SECONDS,
        MINUTES,
        HOURS
    }
    public ShowDuration(String duration) throws IllegalArgumentException {
        //parse and append sequence of <number><s|m|h> to the duration
        Preconditions.nonEmpty(duration, "duration cannot be empty");
        String[] parts = duration.split("(?<=\\d)(?=\\D)");
        Preconditions.ensure(parts.length == 2, "invalid duration format");
        Preconditions.matches(Pattern.compile("\\d+"),parts[0], "invalid duration format");
        try {
            this.duration = Double.parseDouble(parts[0]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid duration format", e);
        }
        String unitStr = parts[1].toLowerCase();
        switch (unitStr) {
            case "s":
                this.unit = ShowDurationUnit.SECONDS;
                break;
            case "m":
                this.unit = ShowDurationUnit.MINUTES;
                break;
            case "h":
                this.unit = ShowDurationUnit.HOURS;
                break;
            default:
                throw new IllegalArgumentException("Invalid duration unit: " + unitStr);
        }
        if (this.duration < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
    }
    public ShowDuration(double duration, ShowDurationUnit unit) throws IllegalArgumentException {
        if (duration < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.duration = duration;
        this.unit = unit;
    }

    public double asSeconds() {
        switch (unit) {
            case SECONDS:
                return duration;
            case MINUTES:
                return duration * 60;
            case HOURS:
                return duration * 3600;
            default:
                throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }

    public double asMinutes() {
        switch (unit) {
            case SECONDS:
                return duration / 60;
            case MINUTES:
                return duration;
            case HOURS:
                return duration * 60;
            default:
                throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }

    public double asHours() {
        switch (unit) {
            case SECONDS:
                return duration / 3600;
            case MINUTES:
                return duration / 60;
            case HOURS:
                return duration;
            default:
                throw new IllegalArgumentException("Unknown unit: " + unit);
        }
    }

    @Override
    public String toString() {
        return duration + " " + unit;
    }
}
