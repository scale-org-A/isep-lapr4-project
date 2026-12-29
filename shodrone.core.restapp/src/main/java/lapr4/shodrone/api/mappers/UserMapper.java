package lapr4.shodrone.api.mappers;


import lapr4.shodrone.api.dto.UserDTO;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Mapper for converting between SystemUser domain entities and UserDTO objects.
 */
public class UserMapper {

    /**
     * Converts a SystemUser domain entity to a UserDTO.
     *
     * @param user the SystemUser to convert
     * @return a UserDTO containing the user's information
     */
    public static UserDTO toDTO(SystemUser user) {
        if (user == null) {
            return null;
        }

        Set<String> roleNames = new HashSet<>();
        user.roleTypes().forEach(role -> roleNames.add(role.toString()));

        return new UserDTO(
                user.identity().toString(),
                user.name().firstName().toString(),
                user.name().lastName().toString(),
                user.email().toString(),
                roleNames,
                user.isActive()
        );
    }

    /**
     * Converts an Iterable of SystemUser domain entities to a list of UserDTOs.
     *
     * @param users the Iterable of SystemUsers to convert
     * @return a list of UserDTOs
     */
    public static Iterable<UserDTO> toDTO(Iterable<SystemUser> users) {
        return StreamSupport.stream(users.spliterator(), false)
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converts role strings to Role objects.
     *
     * @param roleStrings the set of role strings to convert
     * @return a set of Role objects
     */
    public static Set<Role> toRoles(Set<String> roleStrings) {
        Set<Role> roles = new HashSet<>();
        for (String roleString : roleStrings) {
            roles.add(Role.valueOf(roleString));
        }
        return roles;
    }
} 