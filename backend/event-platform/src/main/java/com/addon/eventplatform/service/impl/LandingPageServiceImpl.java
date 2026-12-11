package com.addon.eventplatform.service.impl;


import com.addon.eventplatform.dto.LandingPageResponse;
import com.addon.eventplatform.dto.SaveLandingPageRequest;
import com.addon.eventplatform.entity.Event;
import com.addon.eventplatform.entity.EventLandingPage;
import com.addon.eventplatform.exception.ResourceNotFoundException;
import com.addon.eventplatform.mapper.LandingPageMapper;
import com.addon.eventplatform.repository.EventLandingPageRepository;
import com.addon.eventplatform.repository.EventRepository;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.service.LandingPageService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LandingPageServiceImpl implements LandingPageService {

    private final EventLandingPageRepository landingPageRepository;
    private final EventRepository eventRepository;
    private final OrganizationRepository organizationRepository;
    private final LandingPageMapper landingPageMapper;

    @Override
    @Transactional
    public LandingPageResponse saveLandingPage(
            Long eventId,
            SaveLandingPageRequest request,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        EventLandingPage page = landingPageRepository
                .findByEvent_Id(eventId)
                .orElseGet(EventLandingPage::new);

        page.setEvent(event);
        landingPageMapper.updateEntity(request, page);

        EventLandingPage savedPage = landingPageRepository.save(page);

        return landingPageMapper.toResponse(savedPage);
    }

    @Override
    @Transactional(readOnly = true)
    public LandingPageResponse getLandingPage(Long eventId, String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        eventRepository.findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        EventLandingPage page = landingPageRepository
                .findByEvent_Id(eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Landing page not found"));

        return landingPageMapper.toResponse(page);
    }

    @Override
    @Transactional(readOnly = true)
    public LandingPageResponse getPublicLandingPage(String slug) {

        Event event = eventRepository.findBySlugAndStatus(slug, "PUBLISHED")
                .orElseThrow(() ->
                        new ResourceNotFoundException("Published event not found"));

        EventLandingPage page = landingPageRepository
                .findByEvent_Id(event.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Landing page not found"));

        return landingPageMapper.toResponse(page);
    }
}