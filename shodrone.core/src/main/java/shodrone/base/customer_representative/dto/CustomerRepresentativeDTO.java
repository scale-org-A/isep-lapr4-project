package shodrone.base.customer_representative.dto;

import shodrone.base.customer_representative.domain.RepresentativeStatus;

import eapli.framework.representations.dto.DTO;
import lombok.Data;

@DTO
@Data
public class CustomerRepresentativeDTO {
    private final Long id;
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final String position;
    private final RepresentativeStatus status;
    private final String customerName;

    public CustomerRepresentativeDTO(
        final Long id,
        final String name,
        final String email,
        final String phoneNumber,
        final String position,
        final RepresentativeStatus status,
        final String customerName
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.position = position;
        this.status = status;
        this.customerName = customerName;
    }

}
