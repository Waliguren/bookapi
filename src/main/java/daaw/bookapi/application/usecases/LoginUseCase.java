package daaw.bookapi.application.usecases;

import org.springframework.stereotype.Service;

import daaw.bookapi.application.authentication.PasswordHasher;
import daaw.bookapi.application.authentication.TokenProvider;
import daaw.bookapi.application.dto.LoginRequest;
import daaw.bookapi.application.dto.LoginResponse;
import daaw.bookapi.application.exceptions.InvalidCredentialsException;
import daaw.bookapi.domain.entities.User;
import daaw.bookapi.domain.repositories.UserRepository;

@Service
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TokenProvider tokenProvider;

    public LoginUseCase(

            UserRepository userRepository,
            PasswordHasher passwordHasher,
            TokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tokenProvider = tokenProvider;
    }

    public LoginResponse execute(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordHasher.matches(request.password(),
user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        String token = tokenProvider.generate(user);

        return new LoginResponse(token);
    }

}
