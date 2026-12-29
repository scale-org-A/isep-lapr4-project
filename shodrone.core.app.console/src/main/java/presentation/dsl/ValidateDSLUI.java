package presentation.dsl;

import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.dsl.application.controller.ValidateDSLController;
import shodrone.base.dsl.domain.DetailedValidationResult;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

/**
 * UI for DSL validation functionality.
 * Allows Drone Techs to validate DSL content from files and view detailed results.
 */
public class ValidateDSLUI extends AbstractUI {
    
    private final ValidateDSLController controller = new ValidateDSLController();
    
    @Override
    protected boolean doShow() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║            DSL VALIDATION SYSTEM            ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        
        return validateDSLFromFile();
    }
    
    /**
     * Validates DSL content from a file selected using JFileChooser
     */
    private boolean validateDSLFromFile() {
        System.out.println();
        System.out.println("=== DSL File Validation ===");
        System.out.println("A file chooser dialog will open. Please select the DSL file you want to validate.");
        System.out.println();
        
        try {
            // Create and configure the file chooser
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select DSL File to Validate");
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            
            // Add file filters for common DSL file extensions
            FileNameExtensionFilter dslFilter = new FileNameExtensionFilter(
                "DSL Files (*.dsl, *.txt)", "dsl", "txt");
            FileNameExtensionFilter allFilter = new FileNameExtensionFilter(
                "All Files (*.*)", "*");
            
            fileChooser.addChoosableFileFilter(dslFilter);
            fileChooser.addChoosableFileFilter(allFilter);
            fileChooser.setFileFilter(dslFilter); // Set DSL filter as default
            
            // Show the file chooser dialog
            int result = fileChooser.showOpenDialog(null);
            
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                return processSelectedFile(selectedFile);
            } else {
                System.out.println("File selection cancelled.");
                return true;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error opening file chooser: " + e.getMessage());
            System.out.println("Falling back to console input...");
            return validateDSLFromConsoleInput();
        }
    }
    
    /**
     * Processes the selected file and performs validation
     */
    private boolean processSelectedFile(File selectedFile) {
        try {
            Path path = selectedFile.toPath();
            
            if (!Files.exists(path)) {
                System.out.println("❌ Error: File does not exist: " + selectedFile.getAbsolutePath());
                return true;
            }
            
            if (!Files.isReadable(path)) {
                System.out.println("❌ Error: File is not readable: " + selectedFile.getAbsolutePath());
                return true;
            }
            
            String dslContent = Files.readString(path);
            
            if (dslContent.trim().isEmpty()) {
                System.out.println("❌ Error: File is empty or contains only whitespace.");
                return true;
            }
            
            System.out.println("📁 Selected file: " + path.toAbsolutePath());
            System.out.println("📄 File size: " + Files.size(path) + " bytes");
            System.out.println("🔍 Starting validation...");
            System.out.println();
            
            // Perform DSL validation using the controller
            DetailedValidationResult result = controller.performCompleteValidation(dslContent);
            displayValidationResults(result);
            
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("❌ An error occurred while validating the DSL content: " + e.getMessage());
            return false;
        }
        
        return true;
    }
    
    /**
     * Fallback method for console input if JFileChooser fails
     */
    private boolean validateDSLFromConsoleInput() {
        System.out.println("Please enter the file path manually:");
        String filePath = Utils.readLineFromConsole("Enter file path: ");
        
        if (filePath == null || filePath.trim().isEmpty()) {
            System.out.println("No file path provided.");
            return true;
        }
        
        File file = new File(filePath.trim());
        return processSelectedFile(file);
    }
    
    /**
     * Displays validation results
     */
    private void displayValidationResults(DetailedValidationResult result) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║              VALIDATION RESULTS             ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        
        // Display validation status
        if (result.isValid()) {
            System.out.println("✅ VALIDATION STATUS: VALID");
        } else {
            System.out.println("❌ VALIDATION STATUS: INVALID");
        }
        System.out.println();
        
        // Display validation message
        System.out.println("📝 VALIDATION MESSAGE:");
        System.out.println(result.getMessage());
        System.out.println();
        
        // Display command counts if available
        if (result.getCommandCounts() != null && !result.getCommandCounts().isEmpty()) {
            System.out.println("📊 COMMAND COUNTS:");
            for (Map.Entry<String, Integer> entry : result.getCommandCounts().entrySet()) {
                System.out.println("  🚁 " + entry.getKey() + ": " + entry.getValue() + " commands");
            }
            System.out.println();
        }
        
        // Display errors if any
        if (result.getErrors() != null && !result.getErrors().isEmpty()) {
            System.out.println("🚨 ERRORS (" + result.getErrors().size() + "):");
            for (String error : result.getErrors()) {
                System.out.println("  • " + error);
            }
            System.out.println();
        }
        
        // Display warnings if any
        if (result.getWarnings() != null && !result.getWarnings().isEmpty()) {
            System.out.println("⚠️  WARNINGS (" + result.getWarnings().size() + "):");
            for (String warning : result.getWarnings()) {
                System.out.println("  • " + warning);
            }
            System.out.println();
        }
        
        if (!result.isValid()) {
            System.out.println("❌ DSL content contains errors. Please review and correct your DSL syntax.");
        } else {
            System.out.println("✨ DSL content is valid! No errors found.");
        }
        
        System.out.println();
        System.out.println("Press Enter to continue...");
        Utils.readLineFromConsole("");
    }
    

    
    @Override
    public String headline() {
        return "DSL Validation Tool";
    }
} 