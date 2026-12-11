package com.addon.eventplatform.controller;

import com.addon.eventplatform.dto.OrganizationLoginRequest;
import com.addon.eventplatform.dto.OrganizationLoginResponse;
import com.addon.eventplatform.dto.OrganizationSignupRequest;
import com.addon.eventplatform.dto.OrganizationSignupResponse;
import com.addon.eventplatform.service.OrganizationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

        private final OrganizationService organizationService;

        @PostMapping("/signup")
        public ResponseEntity<?> signup(
                @Valid @RequestBody OrganizationSignupRequest request) {

                OrganizationSignupResponse signupResponse =
                        organizationService.registerOrganization(request);

                return ResponseEntity.status(HttpStatus.CREATED).body(signupResponse);
        }

        @PostMapping("/login")
        public ResponseEntity<OrganizationLoginResponse> login(
                        @Valid @RequestBody OrganizationLoginRequest request) {

                OrganizationLoginResponse response =
                        organizationService.loginOrganization(request);

                return ResponseEntity.ok(response);
        }

        
}