package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.service.LandingPageService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/events")
@RequiredArgsConstructor
public class PublicLandingPageController {

    private final LandingPageService landingPageService;

    @GetMapping("/{slug}/landing-page")
    public ResponseEntity<LandingPageResponse> getPublicLandingPage(
            @PathVariable String slug) {

        return ResponseEntity.ok(
                landingPageService.getPublicLandingPage(slug)
        );
    }
}