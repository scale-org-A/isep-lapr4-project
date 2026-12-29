package presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.showproposal.application.controller.TestShowProposalController;
import shodrone.base.showproposal.domain.ShowProposal;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.List;

public class TestShowProposalUI extends AbstractUI {

    private TestShowProposalController controller = new TestShowProposalController();

    @Override
    protected boolean doShow() {
        List<ShowProposal> availableProposals;
        try {
            availableProposals = controller.getShowProposalsNotTested();
        } catch (Exception e) {
            System.out.println("Error retrieving proposals: " + e.getMessage());
            return false;
        }
        if (availableProposals.isEmpty()) {
            System.out.println("There are no available proposals in DRAFT status.");
            return false;
        }

        final SelectWidget<ShowProposal> proposalSelector = new SelectWidget<>("Select a proposal:", availableProposals);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        proposalSelector.show();
        final ShowProposal selectedProposal = proposalSelector.selectedElement();
        if (selectedProposal == null) {
            System.out.println("No proposal selected. Operation canceled.");
            return false;
        }

        System.out.println("Select Your Text File");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📁 Opening file explorer to select text file...");

        System.setProperty("java.awt.headless", "false");

        File textFile = selectTextFile();
        if (textFile == null) {
            System.out.println("⚠️ No video file selected. Operation canceled.");
            return false;
        }

        System.out.println("✅ Selected video: " + textFile.getName());
        System.out.println("📂 Path: " + textFile.getAbsolutePath());
        System.out.println();
        var success = controller.testShowProposal (textFile);

        if (success) {
            System.out.println("Show proposal " + selectedProposal.getId().toString() + " passed in the test!!");
            controller.acceptTest(selectedProposal);
            return true;
        } else {
            System.out.println("Show proposal " + selectedProposal.getId().toString() + " failed!");
            controller.rejectTest(selectedProposal);
            return false;
        }
    }


    private File selectTextFile() {
        try {
            if (GraphicsEnvironment.isHeadless()) {
                System.out.println("No display available for file chooser dialog.");
                return null;
            }

            java.awt.Toolkit.getDefaultToolkit();

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Input File for Drone Simulation");
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

            FileNameExtensionFilter txtFilter = new FileNameExtensionFilter("Text Files (*.txt)", "txt");
            fileChooser.addChoosableFileFilter(txtFilter);
            fileChooser.setFileFilter(txtFilter);

            String userHome = System.getProperty("user.home");
            File initialDir = new File(userHome);

            File documentsDir = new File(userHome, "Documents");
            if (documentsDir.exists() && documentsDir.isDirectory()) {
                initialDir = documentsDir;
            } else {
                File desktopDir = new File(userHome, "Desktop");
                if (desktopDir.exists() && desktopDir.isDirectory()) {
                    initialDir = desktopDir;
                }
            }

            fileChooser.setCurrentDirectory(initialDir);

            JFrame parentFrame = new JFrame();
            parentFrame.setAlwaysOnTop(true);
            parentFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            parentFrame.setSize(1, 1);
            parentFrame.setLocation(-1000, -1000);
            parentFrame.setVisible(true);

            try {
                int result = fileChooser.showOpenDialog(parentFrame);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();

                    if (!selectedFile.exists() || !selectedFile.isFile()) {
                        return null;
                    }

                    return selectedFile;
                }
            } finally {
                parentFrame.dispose();
            }

            return null;
        } catch (Exception e) {
            return null;
        }
    }



    @Override
    public String headline() {
        return "Test Show Proposal";
    }
}
