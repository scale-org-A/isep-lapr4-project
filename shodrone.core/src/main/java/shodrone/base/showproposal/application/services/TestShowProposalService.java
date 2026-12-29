package shodrone.base.showproposal.application.services;

import eapli.framework.domain.repositories.TransactionalContext;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.application.SocketJava;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.repositories.ShowProposalRepository;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TestShowProposalService {

    private ShowProposalRepository repo;
    private final SocketJava socketJava;
    private final TransactionalContext txCtx;



    public TestShowProposalService() {
        this.txCtx = PersistenceContext.repositories().newTransactionalContext();
        this.repo = PersistenceContext.repositories().showProposals(txCtx);
        this.socketJava = new SocketJava("localhost", 8080);
    }

    public List<ShowProposal> getShowProposalsNotTested() {
        return this.repo.findNotTested();
    }

    public boolean testShowProposal(File simFile) {

        if (!simFile.exists() || !simFile.isFile()) {
            System.err.println("Simulation file does not exist: " + simFile);
            return false;
        }
        try {
            System.out.println("Sending simulation file to server...");
            String simulationResult = socketJava.sendSimulationFile(simFile);
            System.out.println("Simulation Result (received from server):\n" + simulationResult);
            if (simulationResult != null && simulationResult.contains("Validation: PASS")) {
                return true;
            } else {
                return false;
            }
        } catch (IOException e) {
            System.err.println("Failed to communicate with the simulation server.");
            e.printStackTrace();
            return false;
        }
    }

    public void acceptTest(ShowProposal proposal) {
        txCtx.beginTransaction();
        proposal.acceptTest();
        this.repo.save(proposal);
        txCtx.commit();
    }

    public void rejectTest(ShowProposal proposal) {
        txCtx.beginTransaction();
        proposal.rejectTest();
        this.repo.save(proposal);
        txCtx.commit();
    }


    }
