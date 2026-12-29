package shodrone.base.persistence.impl.in_memory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateName;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In-memory implementation of the ProposalTemplateRepository.
 */
public class InMemoryProposalTemplateRepository 
        extends InMemoryDomainRepository<ProposalTemplate, Long>
        implements ProposalTemplateRepository {

    @Override
    public Iterable<ProposalTemplate> findActive() {
        final List<ProposalTemplate> activeTemplates = new ArrayList<>();
        match(e -> e.isActive()).forEach(activeTemplates::add);
        return activeTemplates;
    }

    @Override
    public ProposalTemplate save(ProposalTemplate template) {
        return super.save(template);
    }

    @Override
    public Optional<ProposalTemplate> findByName(TemplateName name) {
        return null;
    }


}
