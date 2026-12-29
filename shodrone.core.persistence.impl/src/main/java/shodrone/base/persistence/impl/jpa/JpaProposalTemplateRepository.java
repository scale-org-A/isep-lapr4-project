package shodrone.base.persistence.impl.jpa;

import com.fasterxml.jackson.databind.annotation.JsonAppend;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateName;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;

import java.util.Optional;

/**
 * JPA implementation of the ProposalTemplateRepository.
 */
public class JpaProposalTemplateRepository extends JpaAutoTxRepository<ProposalTemplate, Long, Long>
        implements ProposalTemplateRepository {

    public JpaProposalTemplateRepository(TransactionalContext autoTx) {
        super(autoTx, "id");
    }


    private EntityManager getEntityManager(){
        EntityManagerFactory factory= Persistence.createEntityManagerFactory("backoffice");
        EntityManager manager= factory.createEntityManager();
        return manager;
    }

    @Override
    public ProposalTemplate save(ProposalTemplate entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Cannot save null entity");
        }
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        ProposalTemplate result;
        if (entity.getId() == null) {
            em.persist(entity);
            result = entity;
        } else {
            ProposalTemplate managed = em.find(ProposalTemplate.class, entity.getId());
            if (managed != null) {
                result = em.merge(entity);
            } else {
                em.persist(entity);
                result = entity;
            }
        }
        tx.commit();
        em.close();
        return result;
    }


    @Override
    public Iterable<ProposalTemplate> findActive() {
        return match("e.active = true");
    }


    @Override
    public Optional<ProposalTemplate> findByName(TemplateName name) {
        final var query = entityManager().createQuery(
                "SELECT t FROM ProposalTemplate t " +
                        "WHERE t.name = :name",
                ProposalTemplate.class
        );
        query.setParameter("name", name);
        return query.getResultList().stream().findFirst();
}
    }
