package com.addon.eventplatform.service.impl;


import com.addon.eventplatform.dto.CreateTicketCategoryRequest;
import com.addon.eventplatform.dto.TicketCategoryResponse;
import com.addon.eventplatform.entity.Event;
import com.addon.eventplatform.entity.Organization;
import com.addon.eventplatform.entity.TicketCategory;
import com.addon.eventplatform.mapper.TicketCategoryMapper;
import com.addon.eventplatform.repository.EventRepository;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.repository.TicketCategoryRepository;
import com.addon.eventplatform.service.TicketCategoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketCategoryServiceImpl implements TicketCategoryService {

    private final TicketCategoryRepository ticketCategoryRepository;
    private final EventRepository eventRepository;
    private final OrganizationRepository organizationRepository;
    private final TicketCategoryMapper ticketCategoryMapper;

    @Override
    public TicketCategoryResponse createTicketCategory(
            Long eventId,
            CreateTicketCategoryRequest request,
            String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        TicketCategory ticketCategory = ticketCategoryMapper.toEntity(request);
        ticketCategory.setEvent(event);

        TicketCategory savedCategory =
                ticketCategoryRepository.save(ticketCategory);

        return ticketCategoryMapper.toResponse(savedCategory);
    }

    @Override
    public List<TicketCategoryResponse> getTicketCategories(
            Long eventId,
            String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        eventRepository.findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        List<TicketCategory> categories =
                ticketCategoryRepository.findByEvent_Id(eventId);

        return categories.stream()
                .map(ticketCategoryMapper::toResponse)
                .toList();
    }

    @Override
    public List<TicketCategoryResponse> getPublicTicketCategories(String slug) {

        Event event = eventRepository
                .findBySlugAndStatus(slug, "PUBLISHED")
                .orElseThrow(() -> new RuntimeException("Published event not found"));

        List<TicketCategory> categories =
                ticketCategoryRepository.findByEvent_Id(event.getId());

        return categories.stream()
                .map(ticketCategoryMapper::toResponse)
                .toList();
    }
}
