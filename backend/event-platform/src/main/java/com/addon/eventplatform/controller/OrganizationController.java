package com.addon.eventplatform.controller;

import com.addon.eventplatform.dto.OrganizationProfileResponse;
import com.addon.eventplatform.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @GetMapping("/me")
    public ResponseEntity<OrganizationProfileResponse> getMyProfile(
            Authentication authentication) {

        String email = authentication.getName();

        OrganizationProfileResponse response =
                organizationService.getOrganizationProfile(email);

        return ResponseEntity.ok(response);
    }
}
