package com.addon.eventplatform.service.impl;


import com.addon.eventplatform.dto.CreateEventRequest;
import com.addon.eventplatform.dto.EventResponse;
import com.addon.eventplatform.dto.UpdateEventRequest;
import com.addon.eventplatform.entity.Event;
import com.addon.eventplatform.entity.Organization;
import com.addon.eventplatform.mapper.EventMapper;
import com.addon.eventplatform.repository.EventRepository;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.service.EventService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final OrganizationRepository organizationRepository;
    private final EventMapper eventMapper;

    @Override
    public EventResponse createEvent(CreateEventRequest request, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventMapper.toEntity(request);

        event.setOrganization(organization);

        Event savedEvent = eventRepository.save(event);

        String slug = request.getName()
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");

        savedEvent.setSlug(slug + "-" + savedEvent.getId());

        savedEvent = eventRepository.save(savedEvent);

        return eventMapper.toResponse(savedEvent);
        
    }

    @Override
    public List<EventResponse> getMyEvents(String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        List<Event> events = eventRepository.findByOrganization_Id(organization.getId());

        return events.stream()
                .map(eventMapper::toResponse)
                .toList();
    }

    @Override
    public EventResponse getEventById(Long eventId, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        return eventMapper.toResponse(event);
    }

    @Override
    public EventResponse updateEvent(Long eventId, UpdateEventRequest request, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        eventMapper.updateEntity(request, event);

        Event updatedEvent = eventRepository.save(event);

        return eventMapper.toResponse(updatedEvent);
    }

    @Override
    public void deleteEvent(Long eventId, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        eventRepository.delete(event);
    }

    @Override
    public EventResponse publishEvent(Long eventId, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setStatus("PUBLISHED");

        Event updatedEvent = eventRepository.save(event);

        return eventMapper.toResponse(updatedEvent);
    }

    @Override
    public EventResponse unpublishEvent(Long eventId, String email) {

        Organization organization = organizationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setStatus("DRAFT");

        Event updatedEvent = eventRepository.save(event);

        return eventMapper.toResponse(updatedEvent);
    }

    @Override
    public EventResponse getPublicEvent(String slug) {

        Event event = eventRepository
                .findBySlugAndStatus(slug, "PUBLISHED")
                .orElseThrow(() -> new RuntimeException("Published event not found"));

        return eventMapper.toResponse(event);
    }

    @Override
     public List<EventResponse> getPublishedEvents() {

        List<Event> events = eventRepository.findByStatus("PUBLISHED");

        return events.stream()
                .map(eventMapper::toResponse)
                .toList();
     }
}