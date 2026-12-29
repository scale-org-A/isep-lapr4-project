package shodrone.base.dsl.application.parser;

import shodrone.base.dsl.application.service.ValidateDSLService;
import shodrone.base.dsl.domain.DSLValidationResult;

import java.util.List;
import java.util.Map;

/**
 * Interface for DSL validation functionality.
 * This interface defines the contract for validating DSL content used in drone figures.
 */
public interface DSLValidator {
    
    /**
     * Validates DSL content and returns a validation result.
     * 
     * @param dslContent The DSL content to validate
     * @return Object containing validation results (implementation specific)
     */
    DSLValidationResult validateDSL(String dslContent);
    
    /**
     * Checks if DSL content is valid.
     * 
     * @param dslContent The DSL content to validate
     * @return true if valid, false otherwise
     */
    boolean isValidDSL(String dslContent);
    
    /**
     * Gets command counts for figures in the DSL content.
     * 
     * @param dslContent The DSL content to analyze
     * @return Map of figure names to their command counts
     */
    Map<String, Integer> getCommandCounts(String dslContent);
    
    /**
     * Gets validation errors for DSL content.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation error messages
     */
    List<String> getValidationErrors(String dslContent);
    
    /**
     * Gets validation warnings for DSL content.
     * 
     * @param dslContent The DSL content to validate
     * @return List of validation warning messages
     */
    List<String> getValidationWarnings(String dslContent);
    
    /**
     * Gets the command count for a specific figure.
     * 
     * @param dslContent The DSL content to analyze
     * @param figureName The name of the figure to get command count for
     * @return The command count for the specified figure, or 0 if not found
     */
    int getCommandCountForFigure(String dslContent, String figureName);
}
