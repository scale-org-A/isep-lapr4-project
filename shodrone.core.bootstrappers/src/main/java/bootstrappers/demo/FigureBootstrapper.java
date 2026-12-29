package bootstrappers.demo;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.customer.application.AddCustomerController;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.figure.application.CreatePublicFigureController;
import shodrone.base.figure.domain.CreationDate;
import shodrone.base.figure.domain.DSLCode;
import shodrone.base.figure.domain.Description;
import shodrone.base.figure.domain.ExclusivityClause;
import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.domain.FigureCatalogueStatus;
import shodrone.base.figure.domain.FigureCode;
import shodrone.base.figure.domain.Keyword;
import shodrone.base.figure.domain.Version;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;


public class FigureBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(FigureBootstrapper.class);
    private final FigureCategoryRepository categoryRepo = PersistenceContext.repositories().categories();
    private  AuthorizationService authz = AuthzRegistry.authorizationService();
    private final AddCustomerController controller = new AddCustomerController();


    @Override
    public boolean execute() {


        // public Figure


        String figureCode = "F010";
        String figureDescription = "quick forward flip";
        int figureVersion = 1;
        String keyword1 = "flip";
        String keyword2 = "aerobatics";
        String catName = "Animals";
        HashSet<String> keywords = new HashSet<>();
        keywords.add(keyword1);
        keywords.add(keyword2);
        FigureRepository repo = PersistenceContext.repositories().figure();
        CustomerRepository customerRepository = PersistenceContext.repositories() .customers();

        registerFigure(figureCode, figureDescription, figureVersion, catName, keywords);

        DSLCode dsl = new DSLCode("DSL version 1.1.23;\n" +
                "\n" +
                "DroneType droneTypeA;\n" +
                "\n" +
                "Position aPos = (0,0,0);\n" +
                "Position anotherPos = (0, 10, 0);\n" +
                "Position vAxis = (0,1,0);\n" +
                "\n" +
                "Velocity aVelocity = 5.1;\n" +
                "Velocity rotVelocity = PI/10;\n" +
                "\n" +
                "Distance aLenght = 20;\n" +
                "\n");


        // private Figure
        FigureCode code = new FigureCode("F011");
        Description description = new Description("horizontal figure-eight pattern at medium speed");
        Version version = new Version(1);
        FigureCatalogueStatus status = FigureCatalogueStatus.ACTIVE;
        String categoryName = "Animals";
        Optional<FigureCategory> category = categoryRepo.findByName(FigureCategoryName.valueOf(categoryName));
        Keyword keyword11 = new Keyword("flip");
        Keyword keyword22 = new Keyword("aerobatics");
        HashSet<Keyword> keywordSet = new HashSet<>();
        keywordSet.add(keyword11);
        keywordSet.add(keyword22);
        CreationDate creationDate = new CreationDate(LocalDate.now());



        final String name = "Exclusive Client";
        final String vatNumber = "PT133456789";
        final String street = "Street";
        final String city = "Porto";
        final String state = "Porto";
        final String postalCode = "4406-123";
        final String country = "Portugal";
        final CustomerType type = CustomerType.VIP;

        Customer customer = controller.registerCustomer(name, vatNumber, street, city, state, postalCode, country, type);


        FigureCategory selectedCategory = category.orElseThrow(() ->
                new IllegalArgumentException("Category with name '" + categoryName + "' not found."));

       var session = authz.session();

       var selectedSession = session.orElseThrow(() ->
                new IllegalArgumentException("Session not found."));

        var creator = selectedSession.authenticatedUser();
        ExclusivityClause exclusivityClause = new ExclusivityClause(customer, LocalDate.now().plusDays(20));


        Figure figure = new Figure(code, description, version, status, selectedCategory, dsl, creationDate,
                null, exclusivityClause, keywordSet, creator );

        repo.save(figure);

        // --- Nova figura F012 com dois DroneTypes ---
        DSLCode dslF012 = new DSLCode(
            "DSL version 1.2.0;\n" +
            "DroneType droneTypeA;\n" +
            "DroneType droneTypeB;\n" +
            "Position p1=(0,0,0);\n" +
            "Position p2=(5,5,0);\n"
        );
        FigureCode codeF012 = new FigureCode("F012");
        Description descF012 = new Description("spiral climb pattern");
        Version verF012     = new Version(1);
        HashSet<Keyword> kwF012 = new HashSet<>();
        kwF012.add(new Keyword("spiral"));
        kwF012.add(new Keyword("climb"));
        Figure figF012 = new Figure(
            codeF012, descF012, verF012, status, selectedCategory,
            dslF012, creationDate, null, exclusivityClause, kwF012, creator
        );
        repo.save(figF012);

        // --- Nova figura F013 com três DroneTypes ---
        DSLCode dslF013 = new DSLCode(
            "DSL version 1.3.0;\n" +
            "DroneType droneTypeX;\n" +
            "DroneType droneTypeY;\n" +
            "DroneType droneTypeZ;\n" +
            "Position a=(0,10,0);\n" +
            "Position b=(10,0,0);\n" +
            "Position c=(0,-10,0);\n"
        );
        FigureCode codeF013 = new FigureCode("F013");
        Description descF013 = new Description("zigzag descent pattern");
        Version verF013     = new Version(1);
        HashSet<Keyword> kwF013 = new HashSet<>();
        kwF013.add(new Keyword("zigzag"));
        kwF013.add(new Keyword("descent"));
        Figure figF013 = new Figure(
            codeF013, descF013, verF013, status, selectedCategory,
            dslF013, creationDate, null, exclusivityClause, kwF013, creator
        );
        repo.save(figF013);


        return true;


    }

    private void registerFigure(String code, String description, int version,
                                String category,
                                HashSet<String> keywords) {
        try {
            CreatePublicFigureController ctrl = new CreatePublicFigureController();

            ctrl.createFigure(code, description, version, category, keywords);



            LOGGER.info("Bootstrapped public figure {} with version {}", code, version);
        } catch (Exception e) {
            LOGGER.error("Error bootstrapping figure {}: {}", code, e.getMessage());
        }
    }



    }


