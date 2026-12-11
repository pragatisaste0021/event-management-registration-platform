package com.addon.eventplatform.controller;

import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.dto.SaveLandingPageRequest;
import com.addon.eventplatform.service.LandingPageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events/{eventId}/landing-page")
@RequiredArgsConstructor
public class LandingPageController {

    private final LandingPageService landingPageService;

    @PutMapping
    public ResponseEntity<LandingPageResponse> saveLandingPage(
            @PathVariable Long eventId,
            @Valid @RequestBody SaveLandingPageRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                landingPageService.saveLandingPage(
                        eventId,
                        request,
                        authentication.getName()
                )
        );
    }

    @GetMapping
    public ResponseEntity<LandingPageResponse> getLandingPage(
            @PathVariable Long eventId,
            Authentication authentication) {

        return ResponseEntity.ok(
                landingPageService.getLandingPage(
                        eventId,
                        authentication.getName()
                )
        );
    }
}