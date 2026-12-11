package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.CreateRegistrationRequest;
import com.addon.eventplatform.dto.RegistrationResponse;
import com.addon.eventplatform.service.RegistrationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping("/public/events/{slug}/tickets/{ticketCategoryId}/registrations")
    public ResponseEntity<RegistrationResponse> registerForEvent(
            @PathVariable String slug,
            @PathVariable Long ticketCategoryId,
            @Valid @RequestBody CreateRegistrationRequest request) {

        RegistrationResponse response =
                registrationService.registerForEvent(
                        slug, ticketCategoryId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/events/{eventId}/registrations")
    public ResponseEntity<List<RegistrationResponse>> getEventRegistrations(
            @PathVariable Long eventId,
            Authentication authentication) {

        List<RegistrationResponse> response =
                registrationService.getEventRegistrations(
                        eventId,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/events/{eventId}/registrations/search")
    public ResponseEntity<List<RegistrationResponse>> searchRegistrations(
            @PathVariable Long eventId,
            @RequestParam String attendeeName,
            Authentication authentication) {

        List<RegistrationResponse> response =
                registrationService.searchRegistrations(
                        eventId,
                        attendeeName,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/events/{eventId}/registrations/search/email")
    public ResponseEntity<List<RegistrationResponse>> searchRegistrationsByEmail(
            @PathVariable Long eventId,
            @RequestParam String attendeeEmail,
            Authentication authentication) {

        List<RegistrationResponse> response =
                registrationService.searchRegistrationsByEmail(
                        eventId,
                        attendeeEmail,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/events/{eventId}/registrations/search/phone")
    public ResponseEntity<List<RegistrationResponse>> searchRegistrationsByPhone(
            @PathVariable Long eventId,
            @RequestParam String attendeePhone,
            Authentication authentication) {

        List<RegistrationResponse> response =
                registrationService.searchRegistrationsByPhone(
                        eventId,
                        attendeePhone,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/events/{eventId}/registrations/filter")
    public ResponseEntity<List<RegistrationResponse>> getRegistrationsByTicketCategory(
            @PathVariable Long eventId,
            @RequestParam Long ticketCategoryId,
            Authentication authentication) {

        List<RegistrationResponse> response =
                registrationService.getRegistrationsByTicketCategory(
                        eventId,
                        ticketCategoryId,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }
}
