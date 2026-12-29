package bootstrappers.demo;

import bootstrappers.BaseBootstrapper;
import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.proposaltemplate.domain.TemplateContent;
import shodrone.base.proposaltemplate.domain.TemplateName;

import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;

/**
 * Bootstrapper for creating initial ProposalTemplate objects.
 */
public class ProposalTemplateBootstrapper extends BaseBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(ProposalTemplateBootstrapper.class);
    private final ProposalTemplateRepository templateRepository;

    public ProposalTemplateBootstrapper() {
        super();
        this.templateRepository = PersistenceContext.repositories().proposalTemplates();
    }

    @Override
    public boolean execute() {
        registerTemplates();
        return true;
    }

    private void registerTemplates() {
        // Create and save standard templates
        createBasicTemplate();

    }

    private void createBasicTemplate() {
        final String text = """
                Exmos. Senhores
                [Company name]
                [Address with postal code and country]
                [VAT Number]
                
                Referência [proposal number] / [date]
                Proposta de Show
                
                A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.
                A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link [link to show simulation video] encontra-se um vídeo com a simulação do show proposto.
                
                Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de [valor do seguro] para o show. Os dados detalhados do show são apresentados em anexo.
                
                Estando certos que seremos alvo da V/ preferência.
                
                Subscrevemo-nos ao dispor.
                
                Melhores cumprimentos,
                
                [CRM Manager Name]
                CRM Manager
                
                [page break]
                
                Anexo – Detalhes do Show [show proposal number]
                
                Local de realização – [GPS coordinates of the location]
                Data – [date of the event]
                Hora – [date of the event]
                Duração – [duration] minutos.
                
                #Lista de drones utilizados
                [model] – [quantity] unidades.
                
                #Lista de figuras
                [position in show] – [figure name]""";


        try {
            final TemplateName name = new TemplateName("Portuguese Template");
            final TemplateContent  content= new TemplateContent(text);
            final ProposalTemplate template = new ProposalTemplate(name, content, "PORTUGUESE");

            templateRepository.save(template);
            LOGGER.info("Created Basic Show Package template");
        } catch (final ConcurrencyException | IntegrityViolationException e) {
            LOGGER.warn("Error creating Basic Show Package template: {}", e.getMessage());
        }
    }


}
