package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
public class FigureCode implements ValueObject {

    @Column(nullable = false)
    private final String figureCode;

    protected FigureCode() {
        //for ORM
        this.figureCode = null;
    }

    public FigureCode(String code) {
        Preconditions.nonEmpty(code, "Figure code cannot be empty.");
        Preconditions.ensure(code.matches("^F\\d{3}$"), "Figure code must match the format 'FXXX' where X are digits.");
        this.figureCode = code;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (FigureCode) obj;
        return this.figureCode.equals(o.figureCode);
    }

    public static FigureCode valueOf(final String code) {
        return new FigureCode(code);
    }

    @Override
    public int hashCode() {
        return figureCode.hashCode();
    }

    @Override
    public String toString() {
        return figureCode;
    }

}
