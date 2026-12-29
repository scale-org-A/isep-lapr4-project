// File: shodrone/base/dronemaintenance/application/DroneMaintenanceException.java
package shodrone.base.dronemaintenance.application;

/**
 * Exceção genérica para erros no caso de uso de manutenção de drone.
 */
public class DroneMaintenanceException extends RuntimeException {
    public DroneMaintenanceException(final String message) {
        super(message);
    }

    public DroneMaintenanceException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
