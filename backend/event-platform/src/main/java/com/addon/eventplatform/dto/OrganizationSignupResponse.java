package com.addon.eventplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrganizationSignupResponse {

    private Long id;
    private String name;
    private String email;
    private String message;
}
