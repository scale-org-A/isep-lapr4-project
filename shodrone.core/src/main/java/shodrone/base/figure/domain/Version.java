package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Embeddable
@Getter
public class Version implements ValueObject {

    @Column(nullable = false)
    private final int version;

    protected Version() {
        //for ORM
        this.version = 0;
    }

    public Version(int number) {
        Preconditions.noneNull(number);
        Preconditions.nonNegative(number, "version cannot be negative.");
        this.version = number;
    }

    public static Version valueOf(int number) {
        return new Version(number);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Version)) return false;
        Version other = (Version) o;
        return this.version == other.version;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.version);
    }

    @Override
    public String toString() {
        return "v"+this.version;
    }
}
