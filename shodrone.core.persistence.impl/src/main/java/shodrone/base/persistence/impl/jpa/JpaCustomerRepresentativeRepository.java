package shodrone.base.persistence.impl.jpa;

import java.util.List;
import java.util.Optional;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import infrastructure.Application;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.domain.RepresentativePhoneNumber;
import shodrone.base.customer_representative.domain.RepresentativeStatus;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;


public class JpaCustomerRepresentativeRepository
        extends JpaAutoTxRepository<CustomerRepresentative, RepresentativePhoneNumber, Long>
        implements CustomerRepresentativeRepository {

    public JpaCustomerRepresentativeRepository(final TransactionalContext tx) {
        super(tx, "id");
    }

    public JpaCustomerRepresentativeRepository(final String puname) {
        super(puname,
                Application.settings().extendedPersistenceProperties(),
                "id");
    }

    @Override
    public CustomerRepresentative save(CustomerRepresentative entity){
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        EntityManager em = entityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        CustomerRepresentative savedEntity = em.merge(entity);

        tx.commit();
        em.close();
        return savedEntity;
    }

    @Override
    public List<CustomerRepresentative> findAllByStatus(RepresentativeStatus status) {
        return entityManager()
                .createQuery("SELECT c FROM CustomerRepresentative c WHERE c.repStatus = :st",
                        CustomerRepresentative.class)
                .setParameter("st", status)
                .getResultList();
    }

    @Override
    public List<CustomerRepresentative> findAllActive() {
        return entityManager()
                .createQuery("SELECT c FROM CustomerRepresentative c WHERE c.repStatus = :status",
                        CustomerRepresentative.class)
                .setParameter("status", RepresentativeStatus.ACTIVE)
                .getResultList();
    }

    @Override
    public Optional<CustomerRepresentative> findById(Long id) {
        return Optional.ofNullable(entityManager().find(CustomerRepresentative.class, id));
    }

    @Override
    public Optional<CustomerRepresentative> ofIdentity(final RepresentativePhoneNumber nr) {
        return entityManager()
                .createQuery(
                        "SELECT c FROM CustomerRepresentative c WHERE c.repPhoneNumber = :nr",
                        CustomerRepresentative.class)
                .setParameter("nr", nr)
                .getResultStream()
                .findFirst();
    }

    @Override
    public void deleteOfIdentity(final RepresentativePhoneNumber nr) {
        ofIdentity(nr).ifPresent(this::remove);
    }

    @Override
    public EntityManager entityManager() {
        return super.entityManager();
    }

    @Override
    public CustomerRepresentative findByEmail(EmailAddress email) {
        try {
            // transforma o EmailAddress em String
            String addr = email.toString();
            
            EntityManager em = entityManager();
            List<CustomerRepresentative> list = em
                .createQuery(
                    "SELECT c FROM CustomerRepresentative c " +
                    " WHERE c.repEmail.repEmail = :emailString",
                    CustomerRepresentative.class
                )
                .setParameter("emailString", addr)
                .getResultList();

            return list.isEmpty() ? null : list.get(0);
        } catch (Exception e) {
            System.err.println("Error in findByEmail for " + email + ": " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

}
