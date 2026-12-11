package com.addon.eventplatform.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationLoginRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;
}
