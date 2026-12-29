package shodrone.base.drone.application;

/**
 * Exception thrown on errors during the usage-registration use case.
 */
public class DroneUsageException extends RuntimeException {
    public DroneUsageException(final String message) {
        super(message);
    }
    public DroneUsageException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
