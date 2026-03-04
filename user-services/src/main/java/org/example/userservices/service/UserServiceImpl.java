package org.example.userservices.service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final WebClient.Builder webClientBuilder;
    private final RestTemplate restTemplate;

    public UserServiceImpl(UserRepository repository,
                           WebClient.Builder webClientBuilder,
                           RestTemplate restTemplate) {
        this.repository = repository;
        this.webClientBuilder = webClientBuilder;
        this.restTemplate = restTemplate;
    }

    @Override
    public UserResponseDTO createUserUsingWebClient(UserRequestDTO dto) {

        User user = mapToEntity(dto);
        User saved = repository.save(user);

        NotificationRequestDTO request =
                new NotificationRequestDTO(saved.getFirstname(), saved.getEmail());

        webClientBuilder.build()
                .post()
                .uri("http://notification-service/notify")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return mapToResponse(saved);
    }

    @Override
    public UserResponseDTO createUserUsingRestTemplate(UserRequestDTO dto) {

        User user = mapToEntity(dto);
        User saved = repository.save(user);

        NotificationRequestDTO request =
                new NotificationRequestDTO(saved.getFirstname(), saved.getEmail());

        restTemplate.postForObject(
                "http://notification-service/notify",
                request,
                String.class
        );

        return mapToResponse(saved);
    }

    private User mapToEntity(UserRequestDTO dto) {
        User user = new User();
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setMobilenumber(dto.getMobilenumber());
        user.setEmail(dto.getEmail());
        user.setCity(dto.getCity());
        user.setState(dto.getState());
        user.setZip(dto.getZip());
        return user;
    }

    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail()
        );
    }
}
