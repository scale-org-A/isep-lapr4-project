package lapr4.shodrone.figure.api;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lapr4.shodrone.figure.application.CreateFigureRequest;
import lapr4.shodrone.figure.application.DecommissionFigureRequest;
import lapr4.shodrone.figure.application.FigureService;
import shodrone.base.figure.domain.Figure;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/figures")
public class FigureResource {

        private static final Logger LOGGER = LoggerFactory.getLogger(FigureResource.class);

    private final FigureService service;

    public FigureResource(FigureService service) {
        this.service = service;
    }

    /**
     * GET /api/figures
     * Returns all figures
     */
    @GetMapping
    public ResponseEntity<List<Figure>> getAllFigures() {
        try {
            List<Figure> figures = service.getAllFigures();
            return ResponseEntity.ok(figures);
        } catch (Exception ex) {
            LOGGER.error("[DEBUG FigureResource] Error fetching all figures", ex);
            throw ex;
        }
    }

    /**
     * GET /api/figures/active
     * Returns all active figures
     */
    @GetMapping("/active")
    public ResponseEntity<List<Figure>> getActiveFigures() {
        try {
            List<Figure> activeFigures = service.getActiveFigures();
            return ResponseEntity.ok(activeFigures);
        } catch (Exception ex) {
            LOGGER.error("[DEBUG FigureResource] Error fetching active figures", ex);
            throw ex;
        }
    }

    /**
     * GET /api/figures/code/{code}
     * Returns all figures with the specified code
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<List<Figure>> getFiguresByCode(@PathVariable String code) {
        try {
            List<Figure> figures = service.getFiguresByCode(code);
            return ResponseEntity.ok(figures);
        } catch (Exception ex) {
            LOGGER.error("[DEBUG FigureResource] Error fetching figures by code: {}", code, ex);
            throw ex;
        }
    }

    /**
     * PUT /api/figures/{code}/decommission
     * Decommissions a figure with the specified code and version
     */
    @PutMapping("/{code}/decommission")
    public ResponseEntity<Void> decommissionFigure(
            @PathVariable String code,
            @RequestBody DecommissionFigureRequest req) {
        try {
            boolean success = service.decommissionFigure(code, req.getVersion());
            if (success) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception ex) {
            LOGGER.error("[DEBUG FigureResource] Error decommissioning figure: {}", code, ex);
            throw ex;
        }
    }

     /**
     * POST /api/figures
     * Cria uma nova figura a partir de CreateFigureRequest.
     * Retorna Location: /api/figures/{designationCode} em vez de usar o ID numérico.
     */
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody CreateFigureRequest req)
            throws URISyntaxException {
        // 1) DEBUG: imprime no log os dados recebidos
        LOGGER.debug("[DEBUG FigureResource] Received CreateFigureRequest: name={}, designationCode={}, categoryId={}, description={}",
                req.getName(), req.getDesignationCode(), req.getCategoryId(), req.getDescription());

        try {
            Figure created = service.createFigure(
                req.getName(),
                req.getDescription(),
                req.getDesignationCode(),
                req.getCategoryId()
            );

            // Usa toString() para obter o código de designação
            String code = created.getFigureCode().toString();
            URI uri = new URI(String.format("/api/figures/%s", code));

            LOGGER.info("[DEBUG FigureResource] Figura criada: designationCode={}", code);
            return ResponseEntity.created(uri).build();

        } catch (Exception ex) {
            // 2) DEBUG: imprime stack trace completo no log
            LOGGER.error("[DEBUG FigureResource] Erro ao criar figura", ex);
            // relança para que o Spring retorne 500
            throw ex;
        }
    }

}
