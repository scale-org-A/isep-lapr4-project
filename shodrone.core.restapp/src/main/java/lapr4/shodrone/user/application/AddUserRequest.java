package lapr4.shodrone.user.application;

import java.util.Set;

/**
 * DTO para criar um novo utilizador.
 */
public class AddUserRequest {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private Set<String> roles;

    public AddUserRequest() { }

    public AddUserRequest(
        String username,
        String password,
        String firstName,
        String lastName,
        String email,
        Set<String> roles
    ) {
        this.username  = username;
        this.password  = password;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.roles     = roles;
    }

    // Getters e Setters
    public String getUsername()     { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword()     { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName()    { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName()     { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail()        { return email; }
    public void setEmail(String email) { this.email = email; }

    public Set<String> getRoles()   { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
}
