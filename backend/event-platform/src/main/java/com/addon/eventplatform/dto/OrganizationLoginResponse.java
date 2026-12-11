package com.addon.eventplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrganizationLoginResponse {
    private String token;
    private Long organizationId;
    private String name;
    private String email;
    private String message;
}
