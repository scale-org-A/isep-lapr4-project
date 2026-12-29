package lapr4.shodrone.user.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import java.util.List;
import java.util.Set;

public interface UserService {

    /**
     * Devolve todos os SystemUser (ativos e inativos).
     */
    Iterable<SystemUser> getAllUsers();

    /**
     * Devolve a lista de papéis disponíveis (nomes das Roles).
     */
    List<String> getAvailableRoles();

    /**
     * Regista um novo utilizador no sistema.
     *
     * @param username  nome de utilizador (único)
     * @param password  senha em texto simples
     * @param firstName primeiro nome
     * @param lastName  apelido
     * @param email     email
     * @param roles     conjunto de nomes de papéis a atribuir
     * @return o SystemUser criado
     */
    SystemUser registerUser(
        String username,
        String password,
        String firstName,
        String lastName,
        String email,
        Set<String> roles
    );
}
