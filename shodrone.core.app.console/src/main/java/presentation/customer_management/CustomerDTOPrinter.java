package presentation.customer_management;

import eapli.framework.visitor.Visitor;
import shodrone.base.customer.dto.CustomerDTO;

public class CustomerDTOPrinter implements Visitor<CustomerDTO> {
    @Override
    public void visit(CustomerDTO visitee) {
            System.out.printf("%-15s%-30s%-30s%-30s",visitee.customerID(),visitee.customerName(),visitee.customerType(),visitee.customerVAT());
    }
}
