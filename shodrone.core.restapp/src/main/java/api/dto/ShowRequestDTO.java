package api.dto;

import java.io.Serializable;

/**
 * Data Transfer Object for show requests.
 */
public class ShowRequestDTO implements Serializable {
    private String id;
    private String customerName;
    private String eventDate;
    private String location;
    private String description;

    /**
     * Default constructor.
     */
    public ShowRequestDTO() {
        // Empty constructor required for Jackson
    }

    /**
     * Gets the ID of this show request.
     *
     * @return The show request ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of this show request.
     *
     * @param id The show request ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the customer who made this show request.
     *
     * @return The customer name
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Sets the name of the customer who made this show request.
     *
     * @param customerName The customer name to set
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * Gets the event date of this show request.
     *
     * @return The event date as a string
     */
    public String getEventDate() {
        return eventDate;
    }

    /**
     * Sets the event date of this show request.
     *
     * @param eventDate The event date to set
     */
    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    /**
     * Gets the location of this show request.
     *
     * @return The location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets the location of this show request.
     *
     * @param location The location to set
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Gets the description of this show request.
     *
     * @return The show request description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of this show request.
     *
     * @param description The show request description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
