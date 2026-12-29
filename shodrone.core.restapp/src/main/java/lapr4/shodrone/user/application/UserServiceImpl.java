package lapr4.shodrone.user.application;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import org.springframework.stereotype.Service;
import shodrone.base.user_management.application.AddUserController;
import shodrone.base.user_management.application.ListUsersController;
import lapr4.shodrone.exceptions.BadRequestException;
import lapr4.shodrone.exceptions.ConflictException;
import lapr4.shodrone.exceptions.NotFoundException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementação de UserService que delega ao controlador EAPLI e faz o
 * tratamento de exceções neste nível, lançando exceções REST‐friendly.
 */
@Service
public class UserServiceImpl implements UserService {

    private final AddUserController addUserController;
    private final ListUsersController listUsersController;

    public UserServiceImpl() {
        this.addUserController   = new AddUserController();
        this.listUsersController = new ListUsersController();
    }

    @Override
    public List<String> getAvailableRoles() {
        Role[] rolesArray = addUserController.getRoleTypes();
        List<String> rolesList = new ArrayList<>();
        for (Role r : rolesArray) {
            rolesList.add(r.toString());
        }
        return rolesList;
    }

    @Override
    public Iterable<SystemUser> getAllUsers() {
        return listUsersController.allUsers();
    }

    @Override
    public SystemUser registerUser(
        String username,
        String password,
        String firstName,
        String lastName,
        String email,
        Set<String> roles
    ) {
        // Converte roles de String para Role
        Set<Role> roleSet = new HashSet<>();
        for (String roleName : roles) {
            Role r = Role.valueOf(roleName);
            roleSet.add(r);
        }

        try {
            // Delegamos ao controlador EAPLI
            return addUserController.addUser(
                username,
                password,
                firstName,
                lastName,
                email,
                roleSet,
                CurrentTimeCalendars.now()
            );

        } catch (IllegalArgumentException ex) {
            // senha fora da política ou dados inválidos → 400 Bad Request
            throw new BadRequestException(ex.getMessage());

        } catch (SecurityException ex) {
            // sem permissão para criar utilizadors → 404 Not Found
            throw new NotFoundException("Utilizador sem permissão para criar utilizadores");

        } catch (IllegalStateException ex) {
            // username ou e-mail já existe → 409 Conflict
            throw new ConflictException("Já existe um utilizador com esse username ou e-mail", ex);

        } catch (Exception ex) {
            // qualquer outro erro de persistência também vira 409
            throw new ConflictException("Já existe um utilizador com esse username ou outro conflito", ex);
        }
    }
}
