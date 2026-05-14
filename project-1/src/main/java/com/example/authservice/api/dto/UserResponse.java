package com.example.authservice.api.dto;

import org.machanism.macha.core.entities.base.contact.Address;
import org.machanism.macha.core.entities.user.User;
import org.machanism.macha.core.entities.user.UserProfile;

import java.util.UUID;

public class UserResponse {

    private UUID id;
    private String email;
    private String firstName;
    private String lastName;
    private AddressDto address;

    public static UserResponse from(User user) {
        UserResponse response = new UserResponse();
        response.id = user.getId();
        UserProfile profile = user.getProfile();
        if (profile != null) {
            response.email = profile.getEmail();
            response.firstName = profile.getFirstName();
            response.lastName = profile.getLastName();
            Address home = profile.getHomeAddress();
            if (home != null) {
                AddressDto dto = new AddressDto();
                dto.setAddress1(home.getAddress1());
                dto.setAddress2(home.getAddress2());
                dto.setCity(home.getCity());
                dto.setState(home.getStateAddress());
                dto.setPostalCode(home.getPostalCode());
                dto.setCountry(home.getCountry());
                dto.setPhoneNumber(home.getPhoneNumber());
                response.address = dto;
            }
        }
        return response;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public AddressDto getAddress() {
        return address;
    }
}
