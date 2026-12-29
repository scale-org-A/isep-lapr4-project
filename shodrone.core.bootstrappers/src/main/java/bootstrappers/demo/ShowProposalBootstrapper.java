package bootstrappers.demo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import shodrone.base.customer.domain.Customer;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.dronemodel.repositories.DroneModelRepository;
import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.domain.FigureCode;
import shodrone.base.figure.domain.Version;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.showproposal.application.AddFigureToProposalController;
import shodrone.base.showproposal.application.ShowProposalBuilder;
import shodrone.base.showproposal.domain.DroneModels;
import shodrone.base.showproposal.domain.Insurance;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.domain.ShowProposalStatus;
import shodrone.base.showproposal.repositories.ProposalTemplateRepository;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;

public class ShowProposalBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(ShowProposalBootstrapper.class);

    private final TransactionalContext txCtx =
        PersistenceContext.repositories().newTransactionalContext();
    private final ShowProposalRepository showProposalRepo =
        PersistenceContext.repositories().showProposals(txCtx);
    private final ShowRequestRepository showRequestRepo =
        PersistenceContext.repositories().showRequest();
    private final ProposalTemplateRepository templateRepo =
        PersistenceContext.repositories().proposalTemplates();
    private final DroneModelRepository droneModelRepo =
        PersistenceContext.repositories().droneModels();
    private final FigureRepository figureRepo =
        PersistenceContext.repositories().figure();

    private final AddFigureToProposalController ctrl =
        new AddFigureToProposalController();

    @Override
    public boolean execute() {
        try {
            txCtx.beginTransaction();
            registerShowProposals();
            txCtx.commit();
            LOGGER.info("Persisted base show proposals with 1,2,3 drone models");

            // Now add figures, mapping only to models actually in each proposal
            for (ShowProposal sp : ctrl.getAllShowProposals()) {
                // extract drone types
                Figure f = sp.getStatus() == ShowProposalStatus.WAITING
                    ? figureRepo.findByFigureCodeAndVersion(new FigureCode("F012"), new Version(1))
                        .orElseThrow(() -> new IllegalArgumentException("F012 not found"))
                    : figureRepo.findByFigureCodeAndVersion(new FigureCode("F013"), new Version(1))
                        .orElseThrow(() -> new IllegalArgumentException("F013 not found"));
                List<String> types = ctrl.extractDroneTypes(f);

                // available models in this proposal
                var inv = sp.getDroneModels().getDroneModels();
                List<DroneModel> available = new ArrayList<>(inv.keySet());

                // build mappings
                Map<String,DroneModel> typeToModel = new java.util.HashMap<>();
                Map<String,Integer> typeToQty   = new java.util.HashMap<>();
                for (int i = 0; i < types.size(); i++) {
                    String type = types.get(i);
                    // cycle through available models if fewer models than types
                    DroneModel dm = available.get(i % available.size());
                    typeToModel.put(type, dm);
                    typeToQty.put(type, inv.get(dm));
                }

                // add at position 0
                ctrl.addFigureToShowProposal(sp, f, typeToQty, typeToModel, 0);
                LOGGER.info("Added {} to {} proposal {}", f.getFigureCode(),
                            sp.getStatus(), sp.identity());
            }

            return true;
        } catch (Exception e) {
            txCtx.rollback();
            LOGGER.error("Failed to bootstrap show proposals with figures: {}", e.getMessage());
            return false;
        }
    }

    private void registerShowProposals() {
        // 1) carrega o ShowRequest original (para a proposta de 1 model)
        ShowRequest originalReq = showRequestRepo.findAll().iterator().next();

        // 2) encontra o CustomerRepresentative do John Doe e seu Customer
        var repRepo = PersistenceContext.repositories().customerRepresentatives();
        var rep = repRepo.findByEmail(EmailAddress.valueOf("gabrielamoteixeira@gmail.com"));
        if (rep == null) {
            throw new IllegalStateException("CustomerRepresentative  não encontrado");
        }
        Customer johnCustomer = rep.getCustomer();

        // 3) filtra todos os ShowRequests em memória para obter apenas os do John Doe
        List<ShowRequest> johnRequests = new ArrayList<>();
        for (ShowRequest sr : showRequestRepo.findAll()) {
            if (sr.getCustomer().sameAs(johnCustomer)) {
                johnRequests.add(sr);
            }
        }
        if (johnRequests.size() < 2) {
            throw new IllegalStateException("Esperava pelo menos 2 ShowRequests para John Doe");
        }
        ShowRequest req1 = johnRequests.get(0);
        ShowRequest req2 = johnRequests.get(1);

        // 4) template e criador (mantidos)
        ProposalTemplate tpl = templateRepo.findAll().iterator().next();
        SystemUser creator = AuthzRegistry.userService()
            .userOfIdentity(Username.valueOf("designer"))
            .orElseThrow(() -> new IllegalArgumentException("Designer not found"));

        List<DroneModel> all = droneModelRepo.findAllDroneModels();

        String videoPath= "uploads/videos/video.mp4";

        // ─────────────── 1 MODEL (permanece com originalReq) ───────────────
        DroneModels dm1 = new DroneModels(Map.of(
            all.get(0), new Quantity(all.get(0).getAmountInInventory())
        ));
        showProposalRepo.save(new ShowProposalBuilder()
            .withShowRequest(originalReq)
            .withTemplate(tpl)
            .withDroneModels(dm1)
            .withTotalDrones(20)
            .withDescription("This is a sample pending proposal for a drone show. It includes a choreographed display with synchronized lighting and movement patterns.")
            .withCreationDate(LocalDate.now())
            .withStatus(ShowProposalStatus.WAITING)
            .withCreator(creator)
            .withInsuranceAmount(new Insurance(5000.0))
                        .withVideo(videoPath)
            .build());

        // ─────────────── 2 MODELS (agora vinculado a req1) ───────────────
        DroneModels dm2 = new DroneModels(Map.of(
            all.get(0), new Quantity(all.get(0).getAmountInInventory()),
            all.get(1), new Quantity(all.get(1).getAmountInInventory())
        ));
        showProposalRepo.save(new ShowProposalBuilder()
            .withShowRequest(originalReq)
            .withTemplate(tpl)
            .withDroneModels(dm2)
            .withTotalDrones(30)
            .withDescription("This is a sample accepted proposal for a drone show. It features an elaborate formation sequence with special lighting effects.")
            .withCreationDate(LocalDate.now().minusDays(5))
            .withStatus(ShowProposalStatus.ACCEPTED)
            .withCreator(creator)
            .withInsuranceAmount(new Insurance(7500.0))
            .build());

        // ─────────────── 3 MODELS (agora vinculado a req2) ───────────────

        showProposalRepo.save(new ShowProposalBuilder()
            .withShowRequest(originalReq)
            .withTemplate(tpl)
            .withDroneModels(dm1)
            .withTotalDrones(15)
            .withDescription("This is a sample rejected proposal for a drone show. It was a simple display with basic patterns.")
            .withCreationDate(LocalDate.now().minusDays(10))
            .withStatus(ShowProposalStatus.REJECTED)
            .withCreator(creator)
            .withInsuranceAmount(new Insurance(3000.0)).withVideo(videoPath)
            .build());

        // ─────────────── 4 MODELS (accepted by customer para req1) ───────────────
        
        DroneModels dm4 = new DroneModels(Map.of(
            all.get(0), new Quantity(all.get(0).getAmountInInventory()),
            all.get(1), new Quantity(all.get(1).getAmountInInventory())
        ));

        showProposalRepo.save(new ShowProposalBuilder()
            .withShowRequest(req1)
            .withTemplate(tpl)
            .withDroneModels(dm1)
            .withTotalDrones(40)
            .withDescription("This is a sample scheduled show proposal for a drone show (accepted by customer) on req1.")
            .withCreationDate(LocalDate.now().minusDays(2))
            .withStatus(ShowProposalStatus.ACCEPTED)
            .withCreator(creator)
            .withInsuranceAmount(new Insurance(9000.0)).withVideo(videoPath)
            .build());

        // ─────────────── 5 MODELS (accepted by customer para req2) ───────────────

        showProposalRepo.save(new ShowProposalBuilder()
            .withShowRequest(req2)
            .withTemplate(tpl)
            .withDroneModels(dm1)
            .withTotalDrones(50)
            .withDescription("This is another scheduled show proposal for a drone show (accepted by customer) on req2.")
            .withCreationDate(LocalDate.now().minusDays(1))
            .withStatus(ShowProposalStatus.WAITING)
            .withCreator(creator)
            .withInsuranceAmount(new Insurance(10000.0)).withVideo(videoPath)
            .build());

    }

}
