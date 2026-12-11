package com.addon.eventplatform.service;

import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.dto.SaveLandingPageRequest;

public interface LandingPageService {

    LandingPageResponse saveLandingPage(
            Long eventId,
            SaveLandingPageRequest request,
            String email
    );

    LandingPageResponse getLandingPage(Long eventId, String email);

    LandingPageResponse getPublicLandingPage(String slug);
}