package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.CreateTicketCategoryRequest;
import com.addon.eventplatform.dto.TicketCategoryResponse;
import com.addon.eventplatform.service.TicketCategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events/{eventId}/tickets")
@RequiredArgsConstructor
public class TicketCategoryController {

    private final TicketCategoryService ticketCategoryService;

    @PostMapping
    public ResponseEntity<TicketCategoryResponse> createTicketCategory(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateTicketCategoryRequest request,
            Authentication authentication) {

        TicketCategoryResponse response =
                ticketCategoryService.createTicketCategory(
                        eventId,
                        request,
                        authentication.getName()
                );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TicketCategoryResponse>> getTicketCategories(
            @PathVariable Long eventId,
            Authentication authentication) {

        List<TicketCategoryResponse> response =
                ticketCategoryService.getTicketCategories(
                        eventId,
                        authentication.getName()
                );

        return ResponseEntity.ok(response);
    }
}
