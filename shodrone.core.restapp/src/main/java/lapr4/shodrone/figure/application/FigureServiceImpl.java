package lapr4.shodrone.figure.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import shodrone.base.figure.domain.Figure;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.figure.application.CreatePublicFigureController;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class FigureServiceImpl implements FigureService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FigureServiceImpl.class);

    private final CreatePublicFigureController controller;
    private final FigureCategoryRepository categoryRepo;

    public FigureServiceImpl() {
        this.controller = new CreatePublicFigureController();
        this.categoryRepo = PersistenceContext.repositories().categories();
    }

    @Override
    @Transactional
    public Figure createFigure(
        String name,
        String description,
        String designationCode,
        String categoryId
    ) {
        LOGGER.debug("[DEBUG FigureServiceImpl] createFigure called with: name={}, designationCode={}, categoryId={}, description={}",
                name, designationCode, categoryId, description);

        int versionNumber = 1;
        HashSet<String> keywords = new HashSet<>();

        Optional<FigureCategory> catOpt = null;
        try {
            catOpt = categoryRepo.findByName(FigureCategoryName.valueOf(categoryId));
        } catch (IllegalArgumentException iae) {
            LOGGER.error("[DEBUG FigureServiceImpl] FiguraCategoryName.valueOf('{}') inválido", categoryId, iae);
            throw new IllegalArgumentException("Categoria inválida: " + categoryId);
        }

        if (catOpt.isEmpty()) {
            LOGGER.error("[DEBUG FigureServiceImpl] Categoria não encontrada: {}", categoryId);
            throw new IllegalArgumentException("Categoria com nome '" + categoryId + "' não encontrada.");
        }

        // Delegando ao controlador legad o EAPLI
        try {
            Figure fig = controller.createFigure(
                designationCode,
                description != null ? description : "",
                versionNumber,
                categoryId,
                keywords
            );
            LOGGER.info("[DEBUG FigureServiceImpl] Figura criada com sucesso: designationCode={}", designationCode);
            return fig;
        } catch (Exception ex) {
            LOGGER.error("[DEBUG FigureServiceImpl] Exceção no CreatePublicFigureController", ex);
            throw ex;
        }
    }

    @Override
    public List<Figure> getAllFigures() {
        return null;
    }

    @Override
    public List<Figure> getActiveFigures() {
        return null;
    }

    @Override
    public List<Figure> getFiguresByCode(String code) {
        return null;
    }

    @Override
    public boolean decommissionFigure(String code, int version) {
        return false;
    }
}
