package lapr4.shodrone.figure.application;

/**
 * Request object for decommissioning a figure
 */
public class DecommissionFigureRequest {
    private int version;

    // Default constructor for JSON deserialization
    public DecommissionFigureRequest() {
    }

    public DecommissionFigureRequest(int version) {
        this.version = version;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }
}
