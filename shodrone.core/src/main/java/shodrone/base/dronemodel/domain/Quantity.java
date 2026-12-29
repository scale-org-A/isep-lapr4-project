package shodrone.base.dronemodel.domain;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
public class Quantity implements Comparable<Quantity> {
    @Getter
    private int quantity;

    protected Quantity() {
        // for ORM only
    }

    public Quantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Quantity o) {
        return Integer.compare(this.quantity, o.quantity);
    }

    @Override
    public String toString() {
        return String.valueOf(quantity);
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Quantity quantity1)) return false;

        return quantity == quantity1.quantity;
    }

    @Override
    public int hashCode() {
        return quantity;
    }
}
