package shodrone.capp.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ShowProposalUpdateStatusDTO(
    /*    validations here to avoid invalid input reaching the service layer, protecting the domain model from
        incorrect data and preserving business rule integrity.*/

        @Pattern(regexp = "^(accepted by customer|rejected by csutomer)$", message = "Value must be 'accepted' or 'rejected'")
        @NotBlank(message = "A status of 'accepted' or 'rejected' must be provided")
        String status,
        String feedback
) {
}
