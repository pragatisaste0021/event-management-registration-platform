package com.addon.eventplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrganizationProfileResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String logoUrl;
    private String description;
}
