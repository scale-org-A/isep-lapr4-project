package shodrone.base.proposaltemplate.application.controller;

import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.proposaltemplate.application.service.ProposalTemplateService;
import shodrone.base.showproposal.repositories.ShowProposalRepository;

import java.util.Set;

public class ConfigureTemplateController {
    private ProposalTemplateService service;


    public ConfigureTemplateController() {
        this.service = new ProposalTemplateService();
    }

    public boolean configureTemplate(String name, String content, String plugin) {
           return this.service.configureTemplate(name, content, plugin);
    }

    public Set<String> getAllTemplatePlugins() {
        return this.service.getAllTemplatePlugins();
    }



}
