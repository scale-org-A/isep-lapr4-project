package shodrone.base.proposaltemplate.dto;

/**
 * Data Transfer Object for proposal templates.
 */

public record ProposalTemplateDTO(
        String name,
        String content,
        String creationDate,
        String plugin
) {
}

