package shodrone.base.proposaltemplate.application.service;

import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.infrastructure.persistence.grammar.GrammarContext;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateContent;
import shodrone.base.proposaltemplate.domain.TemplateName;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;

import java.util.Set;

public class ProposalTemplateService {
    private final ProposalTemplateRepository repo;

    public ProposalTemplateService() {
        this.repo = PersistenceContext.repositories().proposalTemplates();
    }

    public boolean configureTemplate(String name, String content, String plugin) {
        var templateName = new TemplateName(name);
        if (repo.findByName(templateName).isPresent()) {
            throw new IllegalArgumentException("A template with this name already exists.");
        }

        var templateContent = new TemplateContent(content);
        var template = new ProposalTemplate(templateName, templateContent, plugin);
        repo.save(template);
        return true;
    }

    public Set<String> getAllTemplatePlugins() {
        return GrammarContext.grammarTools().getSupportedTemplateTypes();
    }

}
