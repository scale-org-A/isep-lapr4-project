package shodrone.base.programminglanguage.domain;
import eapli.framework.validations.Preconditions;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;


@Getter
@Embeddable

public class LanguageVersion implements ValueObject {
    private final int version;

    protected LanguageVersion() {
        this.version = 0;
    }

    public LanguageVersion(int version) {
        Preconditions.nonNull(version, "The language version cannot be null.");
        Preconditions.nonNegative(version, "The language version cannot be negative.");
        this.version = version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LanguageVersion)) return false;
        LanguageVersion other = (LanguageVersion) o;
        return this.version == other.version;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.version);
    }

    @Override
    public String toString() {
        return "LanguageVersion:"+this.version;
    }
}
