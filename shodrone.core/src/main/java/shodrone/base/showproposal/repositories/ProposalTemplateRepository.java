package shodrone.base.showproposal.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateName;

import java.util.Optional;

/**
 * Repository interface for managing proposal templates.
 */
public interface ProposalTemplateRepository extends DomainRepository<Long, ProposalTemplate> {


    /**
     * Saves a proposal template to the repository.
     *
     * @param template The proposal template to save
     * @return The saved proposal template
     */
    ProposalTemplate save(ProposalTemplate template);

    Optional<ProposalTemplate> findByName(TemplateName name);


    Iterable<ProposalTemplate> findActive();


    Iterable<ProposalTemplate> findAll();
}
