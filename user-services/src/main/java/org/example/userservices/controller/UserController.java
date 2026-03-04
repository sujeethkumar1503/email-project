import org.example.userservices.dto.UserRequestDTO;
import org.example.userservices.dto.UserResponseDTO;
import org.example.userservices.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/webclient")
    public UserResponseDTO createUserWC(@RequestBody UserRequestDTO dto) {
        return service.createUserUsingWebClient(dto);
    }

    @PostMapping("/resttemplate")
    public UserResponseDTO createUserRT(@RequestBody UserRequestDTO dto) {
        return service.createUserUsingRestTemplate(dto);
    }
}