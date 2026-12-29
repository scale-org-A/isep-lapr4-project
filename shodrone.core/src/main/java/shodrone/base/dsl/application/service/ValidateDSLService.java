package shodrone.base.dsl.application.service;

import lombok.extern.slf4j.Slf4j;
import shodrone.base.dsl.application.parser.DSLValidator;
import shodrone.base.dsl.domain.DSLValidationResult;
import shodrone.base.dsl.domain.DetailedValidationResult;
import shodrone.base.figure.domain.DSLCode;
import shodrone.base.infrastructure.persistence.grammar.GrammarContext;


import java.util.List;
import java.util.Map;
import java.util.ArrayList;

/**
 * Service for validating DSL (Domain Specific Language) content.
 * This service provides validation functionality for DSL code used in drone figures.
 */
@Slf4j
public class ValidateDSLService {

    private final DSLValidator dslValidator;

    public ValidateDSLService() {
        // Get the DSL validator from the grammar tool factory
        this.dslValidator = GrammarContext.grammarTools().getDSLValidator();
    }

    /**
     * Gets the DSL validator instance for direct access.
     * This allows the controller to access the DSLValidatorParser.validateDSL() method directly.
     * 
     * @return The DSL validator instance
     */
    public DSLValidator getDSLValidator() {
        return dslValidator;
    }

    /**
     * Validates DSL content provided as a string.
     *
     * @param dslContent The DSL content to validate
     * @return DSLValidationResult containing validation status and any errors/warnings
     */
    public DetailedValidationResult validateDSLContent(String dslContent) {
        if (dslContent == null || dslContent.trim().isEmpty()) {
            return new DetailedValidationResult(false, "DSL content cannot be null or empty");
        }

        try {
            // Use the DSL validator interface - calls DSLValidatorParser.validateDSL()
            DSLValidationResult result = dslValidator.validateDSL(dslContent);

            
            // Extract validation results using reflection
            var isValidMethod = result.getClass().getMethod("isValid");
            var getMessageMethod = result.getClass().getMethod("getMessage");
            
            boolean isValid = (Boolean) isValidMethod.invoke(result);
            String message = (String) getMessageMethod.invoke(result);


            return new DetailedValidationResult(isValid, message, result.getErrors(), result.getWarnings(), result.getCommandCounts());



            
        } catch (Exception e) {
            log.error("Error validating DSL content", e);
            return new DetailedValidationResult(false, "Error during DSL validation: " + e.getMessage());
        }
    }

    /**
     * Validates DSL content from a DSLCode object.
     * 
     * @param dslCode The DSLCode object containing the DSL content
     * @return DSLValidationResult containing validation status and any errors/warnings
     */
    public DetailedValidationResult validateDSLCode(DSLCode dslCode) {
        if (dslCode == null) {
            return new DetailedValidationResult(false, "DSLCode cannot be null");
        }
        
        return validateDSLContent(dslCode.toString());
    }

    /**
     * Checks if DSL content is syntactically and semantically valid.
     * 
     * @param dslContent The DSL content to check
     * @return true if valid, false otherwise
     */
    public boolean isValidDSL(String dslContent) {
        try {
            return dslValidator.isValidDSL(dslContent);
        } catch (Exception e) {
            log.error("Error checking DSL validity", e);
            return false;
        }
    }

    /**
     * Gets validation errors for DSL content.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation error messages
     */
    public List<String> getValidationErrors(String dslContent) {
        try {
            return dslValidator.getValidationErrors(dslContent);
        } catch (Exception e) {
            log.error("Error getting validation errors", e);
            List<String> errors = new ArrayList<>();
            errors.add("Error retrieving validation errors: " + e.getMessage());
            return errors;
        }
    }

    /**
     * Gets validation warnings for DSL content.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation warning messages
     */
    public List<String> getValidationWarnings(String dslContent) {
        try {
            return dslValidator.getValidationWarnings(dslContent);
        } catch (Exception e) {
            log.error("Error getting validation warnings", e);
            return new ArrayList<>();
        }
    }

    /**
     * Gets command counts for figures in the DSL content.
     * 
     * @param dslContent The DSL content to analyze
     * @return Map of figure names to their command counts
     */
    public Map<String, Integer> getCommandCounts(String dslContent) {
        try {
            return dslValidator.getCommandCounts(dslContent);
        } catch (Exception e) {
            log.error("Error getting command counts", e);
            return Map.of();
        }
    }

    /**
     * Gets the command count for a specific figure.
     * 
     * @param dslContent The DSL content to analyze
     * @param figureName The name of the figure to get command count for
     * @return The command count for the specified figure, or 0 if not found
     */
    public int getCommandCountForFigure(String dslContent, String figureName) {
        try {
            return dslValidator.getCommandCountForFigure(dslContent, figureName);
        } catch (Exception e) {
            log.error("Error getting command count for figure: " + figureName, e);
            return 0;
        }
    }

}
