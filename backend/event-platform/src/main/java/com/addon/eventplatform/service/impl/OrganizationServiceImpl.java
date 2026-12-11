package com.addon.eventplatform.service.impl;

import com.addon.eventplatform.dto.OrganizationLoginRequest;
import com.addon.eventplatform.dto.OrganizationLoginResponse;
import com.addon.eventplatform.dto.OrganizationProfileResponse;
import com.addon.eventplatform.dto.OrganizationSignupRequest;
import com.addon.eventplatform.dto.OrganizationSignupResponse;
import com.addon.eventplatform.entity.Organization;
import com.addon.eventplatform.exception.EmailAlreadyExistsException;
import com.addon.eventplatform.mapper.OrganizationMapper;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.security.JwtService;
import com.addon.eventplatform.service.OrganizationService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationMapper organizationMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public OrganizationSignupResponse registerOrganization(OrganizationSignupRequest request) {

        if (organizationRepository.existsByEmail(request.getEmail())) {
            throw  new  EmailAlreadyExistsException("Email is already registered");
        }

        Organization organization = organizationMapper.toEntity(request);

        organization.setPassword(
                passwordEncoder.encode(organization.getPassword())
        );

        Organization saved = organizationRepository.save(organization);

        return organizationMapper.toSignupResponse(saved);
    }

    @Override
    public OrganizationLoginResponse loginOrganization(OrganizationLoginRequest request) {
        
        Organization organization = organizationRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new  EmailAlreadyExistsException("Email is already registered"));

        if (!organization.isActive()) {
            throw new RuntimeException("Organization account is inactive");
        }

        if (!passwordEncoder.matches(request.getPassword(), organization.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(
                organization.getId(),
                organization.getEmail()
        );

        return new OrganizationLoginResponse(
                token,
                organization.getId(),
                organization.getName(),
                organization.getEmail(),
                "Login successful"
        );
    }

    @Override
    public OrganizationProfileResponse getOrganizationProfile(String email) {
        
        Organization organization = organizationRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Organization not found"));

        return new OrganizationProfileResponse(
                organization.getId(),
                organization.getName(),
                organization.getEmail(),
                organization.getPhone(),
                organization.getLogoUrl(),
                organization.getDescription()
        );
    }
}