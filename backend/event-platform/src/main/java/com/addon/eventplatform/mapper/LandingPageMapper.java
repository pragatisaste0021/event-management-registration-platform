
package com.addon.eventplatform.mapper;

import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.dto.SaveLandingPageRequest;
import com.addon.eventplatform.entity.EventLandingPage;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class LandingPageMapper {

    private final ObjectMapper objectMapper;

    public LandingPageMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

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

        if (request.getSections() != null) {
            page.setSectionsJson(
                objectMapper.writeValueAsString(request.getSections())
            );
        }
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

        List<Map<String, Object>> sections = new ArrayList<>();

        if (page.getSectionsJson() != null
                && !page.getSectionsJson().isBlank()) {

            sections = objectMapper.readValue(
                page.getSectionsJson(),
                new TypeReference<List<Map<String, Object>>>() {}
            );
        }

        response.setSections(sections);

        return response;
    }
}
