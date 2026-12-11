package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.CreateEventRequest;
import com.addon.eventplatform.dto.EventResponse;
import com.addon.eventplatform.dto.UpdateEventRequest;
import com.addon.eventplatform.service.EventService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody CreateEventRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        EventResponse response = eventService.createEvent(request, email);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> getMyEvents(
            Authentication authentication) {

        String email = authentication.getName();

        List<EventResponse> events = eventService.getMyEvents(email);

        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> getEventById(
            @PathVariable Long id,
            Authentication authentication) {

        EventResponse response = eventService.getEventById(
                id,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEventRequest request,
            Authentication authentication) {

        EventResponse response = eventService.updateEvent(
                id,
                request,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable Long id,
            Authentication authentication) {

        eventService.deleteEvent(id, authentication.getName());

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/publish")
    public ResponseEntity<EventResponse> publishEvent(
            @PathVariable Long id,
            Authentication authentication) {

        EventResponse response = eventService.publishEvent(
                id,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/unpublish")
    public ResponseEntity<EventResponse> unpublishEvent(
            @PathVariable Long id,
            Authentication authentication) {

        EventResponse response = eventService.unpublishEvent(
                id,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/public/{slug}")
    public ResponseEntity<EventResponse> getPublicEvent(
            @PathVariable String slug) {

        EventResponse response = eventService.getPublicEvent(slug);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/public")
    public ResponseEntity<List<EventResponse>> getPublishedEvents() {

        List<EventResponse> events = eventService.getPublishedEvents();

        return ResponseEntity.ok(events);
    }
}
