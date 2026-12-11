package com.addon.eventplatform.mapper;


import com.addon.eventplatform.dto.CreateEventRequest;
import com.addon.eventplatform.dto.EventResponse;
import com.addon.eventplatform.dto.UpdateEventRequest;
import com.addon.eventplatform.entity.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public Event toEntity(CreateEventRequest request) {

        Event event = new Event();

        event.setName(request.getName());
        event.setDescription(request.getDescription());
        event.setCategory(request.getCategory());
        event.setStartDateTime(request.getStartDateTime());
        event.setEndDateTime(request.getEndDateTime());
        event.setVenue(request.getVenue());
        event.setLocation(request.getLocation());
        event.setEventMode(request.getEventMode());
        event.setOrganizerName(request.getOrganizerName());
        event.setContactEmail(request.getContactEmail());
        event.setBannerUrl(request.getBannerUrl());

        return event;
    }

    public EventResponse toResponse(Event event) {

        return new EventResponse(
                event.getId(),
                event.getName(),
                event.getDescription(),
                event.getCategory(),
                event.getStartDateTime(),
                event.getEndDateTime(),
                event.getVenue(),
                event.getLocation(),
                event.getEventMode(),
                event.getOrganizerName(),
                event.getContactEmail(),
                event.getBannerUrl(),
                event.getStatus(),
                event.getSlug()
        );
    }

    public void updateEntity(UpdateEventRequest request, Event event) {
        event.setName(request.getName());
        event.setDescription(request.getDescription());
        event.setCategory(request.getCategory());
        event.setStartDateTime(request.getStartDateTime());
        event.setEndDateTime(request.getEndDateTime());
        event.setVenue(request.getVenue());
        event.setLocation(request.getLocation());
        event.setEventMode(request.getEventMode());
        event.setOrganizerName(request.getOrganizerName());
        event.setContactEmail(request.getContactEmail());
        event.setBannerUrl(request.getBannerUrl());
    }
}
