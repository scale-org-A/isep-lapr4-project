package lapr4.shodrone.user.api;

import lapr4.shodrone.user.application.AddUserRequest;
import lapr4.shodrone.user.application.UserService;
import lapr4.shodrone.user.api.view.UserView;
import lapr4.shodrone.user.api.view.UserViewMapper;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;

/**
 * REST endpoint para gerenciamento de SystemUser.
 * Toda a conversão de exceções já foi feita no UserServiceImpl,
 * então este Resource não precisa de try/catch para erros de domínio.
 */
@RestController
@CrossOrigin("*")
@RequestMapping("/api/users")
public class UserResource {

    private final UserService userService;
    private final UserViewMapper viewMapper;

    public UserResource(UserViewMapper viewMapper, UserService userService) {
        this.viewMapper  = viewMapper;
        this.userService = userService;
    }

    /**
     * GET /api/users
     * → devolve todos os SystemUser (ativos + inativos).
     */
    @GetMapping
    public Iterable<UserView> getAllUsers() {
        Iterable<SystemUser> domainUsers = userService.getAllUsers();
        return viewMapper.toView(domainUsers);
    }

    /**
     * GET /api/users/roles
     * → devolve lista de papéis (strings) disponíveis.
     */
    @GetMapping("/roles")
    public Iterable<String> getRoles() {
        return userService.getAvailableRoles();
    }

    /**
     * POST /api/users
     * → cria um SystemUser com os dados do corpo JSON.
     * As exceções (BadRequestException, NotFoundException, ConflictException)
     * já foram mapeadas no serviço, então aqui basta retornar 201 e o DTO.
     */
    @PostMapping
    public ResponseEntity<UserView> createUser(@RequestBody AddUserRequest req) throws URISyntaxException {
        SystemUser created = userService.registerUser(
            req.getUsername(),
            req.getPassword(),
            req.getFirstName(),
            req.getLastName(),
            req.getEmail(),
            new HashSet<>(req.getRoles())
        );

        UserView dto = viewMapper.toView(created);
        URI uri = new URI(String.format("/api/users/%s", created.username()));
        return ResponseEntity.created(uri).body(dto);
    }
}
