package bootstrappers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer_representative.application.AddCustomerRepresentativeController;


public class CustomerRepresentativeBootstrapper implements Action{

    private static final Logger LOGGER = LogManager.getLogger(CustomerRepresentativeBootstrapper.class);

    @Override
    public boolean execute() {
        String repName="Gabriela Teixeira";
        String repEmail="gabrielamoteixeira@gmail.com";
        String repPassword="Pass123!";
        String repPhoneNumber="912345678";
        String repPosition="Sales Manager";
        String username="gabi989";

        registerCustomerRepresentative(repName,repEmail,repPassword,repPhoneNumber, repPosition, username);
        return true;
    }

    private void registerCustomerRepresentative(String repName, String repEmail, String repPassword, String repPhoneNumber, String repPosition, String username){
        try{
            AddCustomerRepresentativeController ctrl=new AddCustomerRepresentativeController();
            CustomerDTO customer=ctrl.listCustomers().get(0);
            ctrl.addCustomerRepresentative(repName,repPhoneNumber,repEmail,repPassword,repPosition,customer, username);

            LOGGER.info("Bootstrapped customer representative with name {} using e-mail {}", repName, repEmail);

        } catch (Exception e) {
            LOGGER.error("Error bootstrapping customer representative {}: {}", repName, e.getMessage());
        }

    }
}
