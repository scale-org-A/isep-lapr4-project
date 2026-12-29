package shodrone.capp.resources;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import shodrone.base.showproposal.dto.ScheduledShowDTO;
import shodrone.capp.domain.ShowProposalDTO;
import shodrone.capp.domain.ShowProposalUpdateStatusDTO;
import shodrone.capp.services.ShowProposalService;

import java.util.List;
import java.util.Optional;


/**
 * REST Controller for show proposal operations in the ShoDrone Customer Application.
 * <p>
 * This controller provides endpoints for customers to view show proposals related to their
 * show requests. It uses the ShowProposalService to fetch and process the data.
 * </p>
 */
@RestController
@RequestMapping("api/showproposal")
public class ShowProposalResource {
    
    @Autowired
    private ShowProposalService showProposalService;

    /**
     * Retrieves all show proposals for the authenticated customer representative.
     * <p>
     * This endpoint fetches all show proposals related to the show requests of the
     * customer associated with the authenticated customer representative.
     * </p>
     *
     * @return A list of ShowProposalDTO objects containing the proposal details
     */
    @GetMapping()
    public List<ShowProposalDTO> getShowProposals() {
        return showProposalService.getShowProposalsForCustomerRepresentative();
    }


    @PatchMapping(path = "/{id}")
    public ResponseEntity<ShowProposalDTO> updateShowProposalStatus(@PathVariable("id") String id,
                                                                 @RequestParam("accept") boolean accept,
                                                                 @RequestParam(value = "feedback", required = false) String feedback) {
        var dto = showProposalService.updateStatus(id, accept, feedback);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/waiting")
    public List<ShowProposalDTO> getPendingShowProposals() {
        return showProposalService.getPendingShowProposalsForCustomerRepresentative();
    }


    @GetMapping("/scheduled")
    public List<ScheduledShowDTO> getScheduledShows() {
        return showProposalService.getScheduledShowsForCustomerRepresentative();
    }
}
