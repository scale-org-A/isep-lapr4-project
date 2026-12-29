package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;

import jakarta.persistence.*;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.customer.repositories.CustomerRepository;

import java.util.List;
import java.util.Optional;

public class JpaCustomerRepository extends JpaAutoTxRepository<Customer,Long, EmailAddress> implements CustomerRepository {

    public JpaCustomerRepository(TransactionalContext tx) {
        super(tx, "id");
    }

    private EntityManager getEntityManager() {
        EntityManagerFactory factory = Persistence.
                createEntityManagerFactory("backoffice");
        EntityManager manager = factory.createEntityManager();
        return manager;
    }

    @Override
    public Optional<Customer> findCustomerByVAT(CustomerVAT customerVAT) {
       TypedQuery<Customer> query = getEntityManager().createQuery(
                "SELECT c FROM Customer c WHERE c.customerVAT = :VAT", Customer.class);
        query.setParameter("VAT", customerVAT);
       try {
           return Optional.of(query.getSingleResult());
       } catch (NoResultException e) {
              return Optional.empty();
         } catch (NonUniqueResultException e) {
              throw new IllegalStateException("More than one customer with the same VAT found");
       }
    }

    @Override
    public List<Customer> customerListOfManager(EmailAddress CustomerManager) {
        return List.of();
    }

    @Override
    public Customer save(Customer entity) {
        if (entity == null) {
            throw new IllegalArgumentException();
        }
        
        // Use a single EntityManager and transaction
        EntityManager em = null;
        try {
            em = getEntityManager();
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            
            // Check if entity has an ID already (either detached or new)
            if (entity.identity() == null) {
                em.persist(entity);
            } else {
                entity = em.merge(entity);
            }
            
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    @Override
    public Customer findCustomerById(Long customerId) {
        TypedQuery<Customer> query = getEntityManager().createQuery(
                "SELECT c FROM Customer c WHERE c.id= :id", Customer.class
        );
        query.setParameter("id", customerId);
        return query.getSingleResult();
    }

    @Override
    public List<Customer> findAllCustomers() {
        TypedQuery<Customer> query=getEntityManager().createQuery(
                "SELECT c FROM Customer c", Customer.class
        );
        return query.getResultList();
    }
}
