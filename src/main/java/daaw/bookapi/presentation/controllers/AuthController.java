package daaw.bookapi.presentation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import daaw.bookapi.application.dto.LoginRequest;
import daaw.bookapi.application.dto.LoginResponse;
import daaw.bookapi.application.usecases.LoginUseCase;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = loginUseCase.execute(request);

        return ResponseEntity.ok(response);
    }

}
