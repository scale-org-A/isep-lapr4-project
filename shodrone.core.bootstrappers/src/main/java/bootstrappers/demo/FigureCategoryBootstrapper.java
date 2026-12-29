package bootstrappers.demo;

import eapli.framework.actions.Action;
import shodrone.base.figurecategory.application.AddFigureCategoryController;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Bootstrap some initial FigureCategory data for demo / testing purposes.
 */
public class FigureCategoryBootstrapper implements Action {

    private static final Logger LOGGER = LogManager.getLogger(FigureCategoryBootstrapper.class);

    @Override
    public boolean execute() {
        // name         | description
        registerCategory("Animals",   "Figures representing animals");
        registerCategory("Vehicles",  "All types of vehicle figures");
        registerCategory("Historic",  "Historical or period pieces");
        registerCategory("Science",   "Science & technology themed figures");
        registerCategory("Fantasy",   "Fantasy and mythological figures");
        return true;
    }

    private void registerCategory(final String name, final String description) {
        try {
            AddFigureCategoryController ctrl = new AddFigureCategoryController();

            ctrl.addFigureCategory(name, description);
            LOGGER.info("Bootstrapped FigureCategory [name='{}', desc='{}']", name, description);

        } catch (Exception e) {
            LOGGER.error("Error bootstrapping FigureCategory '{}': {}", name, e.getMessage());
        }
    }
}
