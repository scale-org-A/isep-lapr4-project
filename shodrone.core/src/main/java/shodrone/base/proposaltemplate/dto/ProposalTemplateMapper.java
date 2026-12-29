package shodrone.base.proposaltemplate.dto;
import shodrone.base.figure.domain.CreationDate;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateContent;
import shodrone.base.proposaltemplate.domain.TemplateName;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProposalTemplateMapper {

    public static ProposalTemplateDTO toDTO(ProposalTemplate template) {

        return new ProposalTemplateDTO(
                template.getName().getTemplateName(),
                template.getContent().getContent(),
                template.getCreationDate().toString(),
                template.getPlugin()
        );
    }


    public static ProposalTemplate toDomain(ProposalTemplateDTO dto) {
        return new ProposalTemplate(
                new TemplateName(dto.name()),
                new TemplateContent(dto.content()),
                dto.plugin()


        );
    }
}
