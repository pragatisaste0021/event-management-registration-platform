package com.addon.eventplatform.mapper;

import org.springframework.stereotype.Component;

import com.addon.eventplatform.dto.OrganizationSignupRequest;
import com.addon.eventplatform.dto.OrganizationSignupResponse;
import com.addon.eventplatform.entity.Organization;

@Component
public class OrganizationMapper {

    public Organization toEntity(OrganizationSignupRequest request) {

        Organization organization = new Organization();

        organization.setName(request.getName());
        organization.setEmail(request.getEmail());
        organization.setPhone(request.getPhone());
        organization.setPassword(request.getPassword());
        organization.setLogoUrl(request.getLogoUrl());
        organization.setDescription(request.getDescription());

        return organization;
    }

    public OrganizationSignupResponse toSignupResponse(Organization organization) {

        return new OrganizationSignupResponse(
                organization.getId(),
                organization.getName(),
                organization.getEmail(),
                "Organization registered successfully"
        );
    }
}
