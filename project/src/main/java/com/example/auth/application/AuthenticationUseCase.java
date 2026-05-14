package com.example.auth.application;

import com.example.auth.domain.LoginRequest;
import com.example.auth.domain.LoginResponse;
import org.machanism.macha.core.entities.user.LoginCredential;
import org.machanism.macha.core.entities.user.UserId;
import org.machanism.macha.core.interactors.user.Login;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationUseCase {

    private final Login login;

    public AuthenticationUseCase(Login login) {
        this.login = login;
    }

    public LoginResponse authenticate(LoginRequest request) {
        LoginCredential credential = new LoginCredential(request.email(), request.password());
        UserId userId = login.getUserId(credential);
        return new LoginResponse(
                userId.getId() != null ? userId.getId().toString() : null,
                request.email(),
                "Authentication successful"
        );
    }
}
