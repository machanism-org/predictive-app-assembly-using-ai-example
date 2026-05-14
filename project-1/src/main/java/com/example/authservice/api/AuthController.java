package com.example.authservice.api;

import com.example.authservice.api.dto.LoginRequest;
import com.example.authservice.api.dto.LoginResponse;
import com.example.authservice.api.dto.RegisterRequest;
import com.example.authservice.api.dto.UserResponse;
import jakarta.validation.Valid;
import org.machanism.macha.core.entities.base.contact.Address;
import org.machanism.macha.core.entities.user.LoginCredential;
import org.machanism.macha.core.entities.user.User;
import org.machanism.macha.core.entities.user.UserId;
import org.machanism.macha.core.entities.user.UserProfile;
import org.machanism.macha.core.entities.user.UserRegistrationData;
import org.machanism.macha.core.interactors.user.Login;
import org.machanism.macha.core.interactors.user.UserLookup;
import org.machanism.macha.core.interactors.user.UserRegister;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final Login login;
    private final UserRegister userRegister;
    private final UserLookup userLookup;

    public AuthController(Login login, UserRegister userRegister, UserLookup userLookup) {
        this.login = login;
        this.userRegister = userRegister;
        this.userLookup = userLookup;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        LoginCredential credential = new LoginCredential(request.getEmail(), request.getPassword());
        UserId userId = login.getUserId(credential);
        return new LoginResponse(userId.getId(), userId.getKey());
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        UserRegistrationData data = new UserRegistrationData(request.getEmail(), request.getPassword());

        UserProfile profile = new UserProfile();
        profile.setEmail(request.getEmail());
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());

        if (request.getAddress() != null) {
            Address address = new Address();
            address.setFirstName(request.getFirstName());
            address.setLastName(request.getLastName());
            address.setAddress1(request.getAddress().getAddress1());
            address.setAddress2(request.getAddress().getAddress2());
            address.setCity(request.getAddress().getCity());
            address.setPostalCode(request.getAddress().getPostalCode());
            address.setStateAddress(request.getAddress().getState());
            address.setCountry(request.getAddress().getCountry());
            address.setPhoneNumber(request.getAddress().getPhoneNumber());
            profile.setHomeAddress(address);
        }

        data.setProfile(profile);
        User created = userRegister.execute(data);
        return UserResponse.from(created);
    }

    @GetMapping("/users/{id}")
    public UserResponse getUser(@PathVariable UUID id) {
        User user = userLookup.getUserById(new UserId(id));
        return UserResponse.from(user);
    }
}
