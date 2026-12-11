package com.addon.eventplatform.mapper;

import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.dto.SaveLandingPageRequest;
import com.addon.eventplatform.entity.EventLandingPage;
import org.springframework.stereotype.Component;

@Component
public class LandingPageMapper {

    public void updateEntity(
            SaveLandingPageRequest request,
            EventLandingPage page) {

        page.setHeading(request.getHeading());
        page.setDescription(request.getDescription());
        page.setHighlights(request.getHighlights());
        page.setBannerImageUrl(request.getBannerImageUrl());
        page.setPrimaryColor(request.getPrimaryColor());
        page.setSecondaryColor(request.getSecondaryColor());
        page.setFontFamily(request.getFontFamily());
    }

    public LandingPageResponse toResponse(EventLandingPage page) {

        LandingPageResponse response = new LandingPageResponse();

        response.setId(page.getId());
        response.setHeading(page.getHeading());
        response.setDescription(page.getDescription());
        response.setHighlights(page.getHighlights());
        response.setBannerImageUrl(page.getBannerImageUrl());
        response.setPrimaryColor(page.getPrimaryColor());
        response.setSecondaryColor(page.getSecondaryColor());
        response.setFontFamily(page.getFontFamily());

        return response;
    }
}