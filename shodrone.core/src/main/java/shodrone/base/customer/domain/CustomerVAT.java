package shodrone.base.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import shodrone.base.figurecategory.domain.FigureCategoryName;

@Getter
@Embeddable
public class CustomerVAT implements ValueObject, Comparable<CustomerVAT> {
    @Getter
    private final String vatNumber;

    protected CustomerVAT() {
        // for ORM
        this.vatNumber = null;
    }

    public CustomerVAT(String vatNumber) {
        Preconditions.nonEmpty(vatNumber, "VAT number cannot be empty");
        // Basic European VAT validation - format varies by country but typically has country code
        Preconditions.ensure(isValidEuropeanVAT(vatNumber), "Invalid European VAT number format");
        this.vatNumber = vatNumber;
    }

    /**
     * Basic validation for European VAT numbers
     * This is a simplified validation that checks for:
     * - 2 letter country code
     * - Followed by numbers (some countries include letters)
     * - Proper length (varies by country but typically 8-12 characters)
     */
    private boolean isValidEuropeanVAT(String vat) {
        // Simple regex for European VAT numbers
        // Format: 2 letter country code + numbers and possibly letters
        return vat.matches("^[A-Z]{2}[0-9A-Z]{6,12}$");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (CustomerVAT) obj;
        return this.vatNumber.equals(o.vatNumber);
    }

    @Override
    public String toString() {
        return vatNumber;
    }

    @Override
    public int compareTo(CustomerVAT o) {
        if (this.equals(o)){
            return 0;
        }else {
            return 1;
        }
    }

    public static CustomerVAT valueOf(String rawVat) {
        return new CustomerVAT(rawVat);
    }
}