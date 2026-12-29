package presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.showproposal.application.controller.AddVideoToProposalController;
import shodrone.base.showproposal.domain.ShowProposal;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.util.List;


/**
 * UI for adding videos to show proposals.
 */
public class AddVideoToProposalUI extends AbstractUI {
    private final AddVideoToProposalController controller = new AddVideoToProposalController();

    @Override
    protected boolean doShow() {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                🎬 ADD VIDEO TO SHOW PROPOSAL 🎬               ║");
        System.out.println("║             Enhance your proposal with visual magic!          ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();

        // Get available proposals
        List<ShowProposal> availableProposals;
        try {
            availableProposals = controller.getAvailableProposals();
        } catch (Exception e) {
            System.out.println("❌ Error retrieving proposals: " + e.getMessage());
            return false;
        }

        if (availableProposals.isEmpty()) {
            System.out.println("📭 There are no available proposals in DRAFT status.");
            System.out.println("💡 Create a show proposal first, then come back to add a video!");
            return false;
        }

        // Select a proposal
        System.out.println("📋 STEP 1: Choose Your Show Proposal");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        final SelectWidget<ShowProposal> proposalSelector = new SelectWidget<>("🎯 Select a proposal:", availableProposals);
        proposalSelector.show();
        final ShowProposal selectedProposal = proposalSelector.selectedElement();
        if (selectedProposal == null) {
            System.out.println("⚠️ No proposal selected. Operation canceled.");
            return false;
        }
        System.out.println("✅ Selected proposal: " + selectedProposal.getId());
        System.out.println();

        // Open file explorer to select video file
        System.out.println("🎥 STEP 2: Select Your Video File");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📁 Opening file explorer to select video file...");
        
        // Force the system to enable GUI mode
        System.setProperty("java.awt.headless", "false");
        
        File videoFile = selectVideoFile();
        if (videoFile == null) {
            System.out.println("⚠️ No video file selected. Operation canceled.");
            return false;
        }
        
        System.out.println("✅ Selected video: " + videoFile.getName());
        System.out.println("📂 Path: " + videoFile.getAbsolutePath());
        System.out.println();

        // Enter video description
        System.out.println("✍️ STEP 3: Describe Your Video");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        final String description = Console.readLine("📝 Enter video description (make it captivating!):");
        if (description == null || description.trim().isEmpty()) {
            System.out.println("❌ Description cannot be empty. Every great video needs a story!");
            return false;
        }
        System.out.println("✅ Description added: \"" + (description.length() > 50 ? description.substring(0, 47) + "..." : description) + "\"");
        System.out.println();

        try {
            System.out.println("🚀 UPLOADING YOUR VIDEO...");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            
            // Upload the video
            ShowProposal updatedProposal = controller.uploadVideo(
                    selectedProposal.getId().toString(),
                    videoFile,
                    description
            );

            System.out.println();
            System.out.println("╔══════════════════════════════════════════════════════════════╗");
            System.out.println("║  🎊🎉🎊🎉🎊🎉  SUCCESS!  🎉🎊🎉🎊🎉🎊  ║");
            System.out.println("╚══════════════════════════════════════════════════════════════╝");
            System.out.println("🎬 Video uploaded successfully to your proposal!");
            System.out.println();
            System.out.println("📋 Updated Proposal Details:");
            System.out.println("   🆔 Proposal ID: " + updatedProposal.getId());
            System.out.println("   🎥 Video Path: " + updatedProposal.getVideoPath());
            System.out.println("   📝 Video Description: " + updatedProposal.getVideoDescription());
            System.out.println();
            System.out.println("🌟 Your proposal is now enhanced with visual magic! ✨");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("         🎬 Thank you for using Shodrone Video Upload! 🎬");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println();
            
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error uploading video: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("❌ Error saving video file: " + e.getMessage());
            return false;
        }
    }

    /**
     * Opens a file chooser dialog to select a video file.
     *
     * @return The selected video file, or null if no file was selected
     */
    private File selectVideoFile() {
        try {
            // Multiple attempts to ensure we're not in headless mode
            System.setProperty("java.awt.headless", "false");
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");
            
            // Debug information
            System.out.println("🔧 Debug: java.awt.headless = " + System.getProperty("java.awt.headless"));
            System.out.println("🔧 Debug: GraphicsEnvironment.isHeadless() = " + GraphicsEnvironment.isHeadless());
            System.out.println("🔧 Debug: Display = " + System.getenv("DISPLAY"));
            
            // Check if we have a display available
            if (GraphicsEnvironment.isHeadless()) {
                System.out.println("❌ No display available for file chooser dialog.");
                System.out.println("💡 Please run the application in a GUI environment.");
                return null;
            }

            // Force initialization of the GUI toolkit
            try {
                java.awt.Toolkit.getDefaultToolkit();
                System.out.println("✅ GUI Toolkit initialized successfully");
            } catch (Exception e) {
                System.out.println("❌ Failed to initialize GUI Toolkit: " + e.getMessage());
                return null;
            }

            System.out.println("🎯 Creating JFileChooser...");
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Video File for Show Proposal");
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            
            // Add video file filters
            FileNameExtensionFilter videoFilter = new FileNameExtensionFilter(
                    "Video Files (*.mp4, *.avi, *.mov, *.wmv, *.flv, *.mkv)", 
                    "mp4", "avi", "mov", "wmv", "flv", "mkv"
            );
            FileNameExtensionFilter mp4Filter = new FileNameExtensionFilter("MP4 Videos (*.mp4)", "mp4");
            FileNameExtensionFilter aviFilter = new FileNameExtensionFilter("AVI Videos (*.avi)", "avi");
            FileNameExtensionFilter movFilter = new FileNameExtensionFilter("MOV Videos (*.mov)", "mov");
            
            fileChooser.addChoosableFileFilter(videoFilter);
            fileChooser.addChoosableFileFilter(mp4Filter);
            fileChooser.addChoosableFileFilter(aviFilter);
            fileChooser.addChoosableFileFilter(movFilter);
            fileChooser.setFileFilter(videoFilter); // Set default filter
            
            // Set initial directory to user's home or a common video directory
            String userHome = System.getProperty("user.home");
            File initialDir = new File(userHome);
            
            // Try to find a Videos directory
            File videosDir = new File(userHome, "Videos");
            if (videosDir.exists() && videosDir.isDirectory()) {
                initialDir = videosDir;
            } else {
                File documentsDir = new File(userHome, "Documents");
                if (documentsDir.exists() && documentsDir.isDirectory()) {
                    initialDir = documentsDir;
                } else {
                    File desktopDir = new File(userHome, "Desktop");
                    if (desktopDir.exists() && desktopDir.isDirectory()) {
                        initialDir = desktopDir;
                    }
                }
            }
            
            fileChooser.setCurrentDirectory(initialDir);
            System.out.println("📂 Initial directory set to: " + initialDir.getAbsolutePath());

            System.out.println("🔍 Opening file chooser dialog...");
            System.out.println("📋 ** LOOK FOR THE FILE CHOOSER WINDOW - IT SHOULD BE OPENING NOW **");
            System.out.println("📋 ** THE DIALOG MIGHT APPEAR BEHIND OTHER WINDOWS **");
            
            // Create a simple frame to parent the dialog (helps with visibility)
            JFrame parentFrame = new JFrame();
            parentFrame.setAlwaysOnTop(true);
            parentFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            parentFrame.setSize(1, 1);
            parentFrame.setLocation(-1000, -1000); // Move off-screen
            parentFrame.setVisible(true);
            
            try {
                int result = fileChooser.showOpenDialog(parentFrame);
                
                System.out.println("🔧 Debug: File chooser returned result = " + result);
                
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    System.out.println("✅ File selected: " + selectedFile.getAbsolutePath());
                    
                    // Validate that it's a valid video file
                    if (!selectedFile.exists() || !selectedFile.isFile()) {
                        System.out.println("❌ Selected file does not exist or is not a valid file.");
                        return null;
                    }
                    
                    // Check file size (optional - warn if file is very large)
                    long fileSizeInMB = selectedFile.length() / (1024 * 1024);
                    if (fileSizeInMB > 500) { // 500MB warning
                        System.out.println("⚠️ Warning: Large file selected (" + fileSizeInMB + "MB). Upload may take some time.");
                    }
                    
                    return selectedFile;
                } else if (result == JFileChooser.CANCEL_OPTION) {
                    System.out.println("🚫 File selection was cancelled by user.");
                } else {
                    System.out.println("❌ An error occurred during file selection.");
                }
            } finally {
                // Clean up the parent frame
                parentFrame.dispose();
            }
            
            return null; // User canceled the dialog or error occurred
            
        } catch (Exception e) {
            System.out.println("❌ Error opening file chooser: " + e.getMessage());
            e.printStackTrace();
            System.out.println("💡 Try checking if your IntelliJ run configuration has proper GUI support enabled.");
            return null;
        }
    }

    @Override
    public String headline() {
        return "🎬✨ Add Video to Show Proposal ✨🎬";
    }
}
