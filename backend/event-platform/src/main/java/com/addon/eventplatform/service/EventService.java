package com.addon.eventplatform.service;


import java.util.List;

import com.addon.eventplatform.dto.CreateEventRequest;
import com.addon.eventplatform.dto.EventResponse;
import com.addon.eventplatform.dto.UpdateEventRequest;

public interface EventService {

    EventResponse createEvent(CreateEventRequest request, String email);

    List<EventResponse> getMyEvents(String email);

    EventResponse getEventById(Long eventId, String email);

    EventResponse updateEvent(Long eventId, UpdateEventRequest request, String email);

    void deleteEvent(Long eventId, String email);

    EventResponse publishEvent(Long eventId, String email);

    EventResponse unpublishEvent(Long eventId, String email);

    EventResponse getPublicEvent(String slug);

    List<EventResponse> getPublishedEvents();
}
