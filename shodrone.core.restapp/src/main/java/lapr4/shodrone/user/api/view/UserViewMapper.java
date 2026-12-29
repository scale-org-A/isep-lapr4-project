package lapr4.shodrone.user.api.view;

import org.springframework.stereotype.Component;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Mapper que converte SystemUser (domínio EAPLI) no DTO UserView.
 */
@Component
public class UserViewMapper {

    /**
     * Converte uma única entidade SystemUser em UserView.
     */
    public UserView toView(SystemUser user) {
        UserView v = new UserView();
        // Username é um VO, expõe toString()
        v.setUsername(user.username().toString());
        // EmailAddress expõe toString()
        v.setEmail(user.email().toString());
        // Name expõe primeiro + último nome em toString()
        v.setFirstName(user.name().toString());
        // Não há método para lastName isolado; deixamos em branco
        v.setLastName("");

        // Extrai papéis (Role) para Set<String>
        Set<String> roles = new HashSet<>();
        for (Role r : user.roleTypes()) {
            roles.add(r.toString());
            System.out.println("[DEBUG] UserViewMapper → role adicionada: " + r.toString());
        }
        v.setRoles(roles);

        System.out.println("[DEBUG] UserViewMapper.toView → a mapear SystemUser: " 
            + user.username());
        
        v.setActive(user.isActive());
        
        return v;
    }

    /**
     * Converte uma coleção de SystemUser para lista de UserView.
     */
    public List<UserView> toView(Iterable<SystemUser> users) {
        List<UserView> list = new ArrayList<>();
        for (SystemUser u : users) {
            list.add(toView(u));
        }
        return list;
    }
}
