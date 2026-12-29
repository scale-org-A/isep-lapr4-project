package shodrone.base.dsl.application.controller;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import lombok.extern.slf4j.Slf4j;
import shodrone.base.dsl.application.service.ValidateDSLService;

import shodrone.base.dsl.domain.DSLValidationResult;
import shodrone.base.dsl.domain.DetailedValidationResult;
import shodrone.base.dsl.domain.EnhancedValidationResult;
import shodrone.base.figure.domain.DSLCode;
import shodrone.base.user_management.domain.Roles;

import java.util.List;
import java.util.Map;

/**
 * Controller for DSL validation use cases.
 * Handles validation requests for DSL content used in drone figures.
 */
@UseCaseController
@Slf4j
public class ValidateDSLController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ValidateDSLService service;

    public ValidateDSLController() {
        this.service = new ValidateDSLService();
    }

    /**
     * Validates DSL content provided as a string.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to validate
     * @return DSLValidationResult containing validation status and messages
     */
    public DetailedValidationResult validateDSLContent(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Validating DSL content");
        return service.validateDSLContent(dslContent);
    }

    /**
     * Validates DSL content from a DSLCode object.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslCode The DSLCode object containing the DSL content
     * @return DSLValidationResult containing validation status and messages
     */
    public DetailedValidationResult validateDSLCode(DSLCode dslCode) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Validating DSL code object");
        return service.validateDSLCode(dslCode);
    }

    /**
     * Checks if DSL content is valid.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to check
     * @return true if valid, false otherwise
     */
    public boolean isValidDSL(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        return service.isValidDSL(dslContent);
    }

    /**
     * Gets validation errors for DSL content.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation error messages
     */
    public List<String> getValidationErrors(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Getting validation errors for DSL content");
        return service.getValidationErrors(dslContent);
    }

    /**
     * Gets validation warnings for DSL content.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation warning messages
     */
    public List<String> getValidationWarnings(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Getting validation warnings for DSL content");
        return service.getValidationWarnings(dslContent);
    }

    /**
     * Gets command counts for figures in the DSL content.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to analyze
     * @return Map of figure names to their command counts
     */
    public Map<String, Integer> getCommandCounts(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Getting command counts for DSL content");
        return service.getCommandCounts(dslContent);
    }

    /**
     * Performs a complete validation of DSL content including syntax, semantics, and analysis.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to validate
     * @return DetailedValidationResult containing all validation information
     */
    public DetailedValidationResult performCompleteValidation(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Performing complete DSL validation");
        
        DetailedValidationResult basicResult = service.validateDSLContent(dslContent);


        return basicResult;
    }

    /**
     * Validates DSL content and returns enhanced validation results.
     * This method uses the DSLValidatorParser.validateDSL() method through the service layer.
     * Requires DRONE_TECH or POWER_USER authorization.
     * 
     * @param dslContent The DSL content to validate
     * @return EnhancedValidationResult containing detailed validation information
     */
    public EnhancedValidationResult validateDSLWithDetails(String dslContent) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);
        
        log.info("Performing enhanced DSL validation");
        
        try {
            // Get the raw result from the DSL validator (DSLValidatorParser.validateDSL)
            Object rawResult = service.getDSLValidator().validateDSL(dslContent);
            
            // Extract detailed information using reflection
            var isValidMethod = rawResult.getClass().getMethod("isValid");
            var getMessageMethod = rawResult.getClass().getMethod("getMessage");
            var getDroneTypeMethod = rawResult.getClass().getMethod("getDroneType");
            var getPauseDurationMethod = rawResult.getClass().getMethod("getPauseDuration");
            var getFiguresMethod = rawResult.getClass().getMethod("getFigures");
            var getErrorsMethod = rawResult.getClass().getMethod("getErrors");
            var getWarningsMethod = rawResult.getClass().getMethod("getWarnings");
            var getCommandCountsMethod = rawResult.getClass().getMethod("getCommandCounts");
            
            boolean isValid = (Boolean) isValidMethod.invoke(rawResult);
            String message = (String) getMessageMethod.invoke(rawResult);
            String droneType = (String) getDroneTypeMethod.invoke(rawResult);
            int pauseDuration = (Integer) getPauseDurationMethod.invoke(rawResult);
            @SuppressWarnings("unchecked")
            List<Object> figures = (List<Object>) getFiguresMethod.invoke(rawResult);
            @SuppressWarnings("unchecked")
            List<String> errors = (List<String>) getErrorsMethod.invoke(rawResult);
            @SuppressWarnings("unchecked")
            List<String> warnings = (List<String>) getWarningsMethod.invoke(rawResult);
            @SuppressWarnings("unchecked")
            Map<String, Integer> commandCounts = (Map<String, Integer>) getCommandCountsMethod.invoke(rawResult);
            
            return new EnhancedValidationResult(
                isValid, message, droneType, pauseDuration, 
                figures != null ? figures.size() : 0, 
                errors, warnings, commandCounts
            );
            
        } catch (Exception e) {
            log.error("Error performing enhanced DSL validation", e);
            return new EnhancedValidationResult(
                false, "Error during validation: " + e.getMessage(), 
                null, 0, 0, List.of(e.getMessage()), List.of(), Map.of()
            );
        }
    }
}
