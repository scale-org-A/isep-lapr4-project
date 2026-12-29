package shodrone.base.figure.domain;


import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.*;
import lombok.Getter;
import eapli.framework.validations.Preconditions;
import shodrone.base.customer.domain.Customer;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
@Getter
public class ExclusivityClause implements ValueObject {

    @ManyToOne
    private final Customer customer;

    private final LocalDate exclusivityDate;

    protected ExclusivityClause() {
        //for ORM
        this.customer = null;
        this.exclusivityDate = null;
    }

    public ExclusivityClause(Customer customer, LocalDate exclusivityDate) {

        Preconditions.nonNull(customer, "Customer cannot be null");
        Preconditions.nonNull(exclusivityDate, "Exclusivity date cannot be null");
        this.customer = customer;
        this.exclusivityDate = exclusivityDate;
    }

    private static boolean isDateValid(final LocalDate exclusivityDate) {
        return !exclusivityDate.isBefore(LocalDate.now());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExclusivityClause that = (ExclusivityClause) o;
        return Objects.equals(customer, that.customer) && Objects.equals(exclusivityDate, that.exclusivityDate);
    }


    @Override
    public String toString() {
        return exclusivityDate.toString() + customer.getRepresentatives();
    }
}
