// File: shodrone/base/droneusage/application/RegisterUsageController.java
package shodrone.base.drone.application;

import eapli.framework.application.UseCaseController;

/**
 * Controller for the register-usage use case.
 */
@UseCaseController
public class RegisterUsageController {

    private final RegisterUsageService service = new RegisterUsageService();

    /**
     * Registers usage on a drone by serial number.
     *
     * @param droneSerial the drone’s serial number
     * @param usageHHMM   usage time in "HH:mm" format
     */
    public void registerUsage(final String droneSerial, final String usageHHMM) {
        service.registerUsage(droneSerial, usageHHMM);
    }
}
