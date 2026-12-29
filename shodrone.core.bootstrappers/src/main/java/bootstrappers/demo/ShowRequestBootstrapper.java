package bootstrappers.demo;

import java.util.Calendar;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import eapli.framework.general.domain.model.EmailAddress;
import shodrone.base.customer.application.AddCustomerController;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.base.utils.Address;

public class ShowRequestBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(ShowRequestBootstrapper.class);
    private final AddCustomerController controller = new AddCustomerController();

    @Override
    public boolean execute() {
        registerShowRequest();
        return true;
    }

    private void registerShowRequest() {
        // --- 1) bootstrap do customer “ShowRequest Customer Ltd” ---
        final String name = "ShowRequest Customer Ltd";
        final String vatNumber = "PT123456780";
        final String street = "123 Main Street";
        final String city = "Porto";
        final String state = "Porto";
        final String postalCode = "4000-123";
        final String country = "Portugal";
        final CustomerType type = CustomerType.REGULAR;
        Customer customer;

        try {
            customer = controller.registerCustomer(
                name, vatNumber, street, city, state, postalCode, country, type);
            LOGGER.info("Registered regular customer: {}", name);
        } catch (Exception e) {
            LOGGER.error("Failed to register Show Request Holder: {}", e.getMessage());
            throw new RuntimeException("Failed to register Show Request Holder", e);
        }

        // 2) primeiro ShowRequest em 10 dias, duração "1h"
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, 10);
        dt = c.getTime();
        Address address = new Address("Rua da Alegria", "Lisboa", "Lisboa", "1234-123", "Portugal");

        ShowRequest req0 = new ShowRequest(
            "Proper bunch of drones, all in the sky, flying high",
            1,
            dt,
            address,
            true,
            "No special indications",
            "1h",            // válido: 1 hora
            customer
        );
        ShowRequestRepository repository = PersistenceContext.repositories().showRequest();
        repository.save(req0);

        // --- 3) extra ShowRequests para John Doe (ID 7952) ---
        // busca o CustomerRepresentative e depois o Customer
        var repRepo = PersistenceContext.repositories().customerRepresentatives();
        EmailAddress repEmail = EmailAddress.valueOf("gabrielamoteixeira@gmail.com");
        CustomerRepresentative rep = repRepo.findByEmail(repEmail);
        if (rep == null) {
            LOGGER.warn("CustomerRepresentative with email {} not found – skipping extra ShowRequests", repEmail);
            return;
        }
        Customer johnCustomer = rep.getCustomer();

        // 3.1) em 5 dias, duração "45m"
        Calendar c1 = Calendar.getInstance();
        c1.add(Calendar.DATE, 5);
        ShowRequest req1 = new ShowRequest(
            "Sunset formation routine",
            10,
            c1.getTime(),
            new Address("Avenida da Liberdade", "Lisboa", "Lisboa", "1250-140", "Portugal"),
            false,
            "No special notes",
            "45m",           // válido: 45 minutos
            johnCustomer
        );
        repository.save(req1);
        LOGGER.info("Bootstrapped extra ShowRequest #1 for John Doe's customer");

        // 3.2) em 20 dias, duração "90m"
        Calendar c2 = Calendar.getInstance();
        c2.add(Calendar.DATE, 20);
        ShowRequest req2 = new ShowRequest(
            "Night sky constellation show",
            15,
            c2.getTime(),
            new Address("Praça do Comércio", "Lisboa", "Lisboa", "1100-148", "Portugal"),
            true,
            "Include logo formation",
            "90m",           // válido: 90 minutos
            johnCustomer
        );
        repository.save(req2);
        LOGGER.info("Bootstrapped extra ShowRequest #2 for John Doe's customer");
    }

}
