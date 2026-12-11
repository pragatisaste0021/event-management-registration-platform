package com.addon.eventplatform.controller;

import com.addon.eventplatform.dto.TicketCategoryResponse;
import com.addon.eventplatform.service.TicketCategoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/events")
@RequiredArgsConstructor
public class PublicTicketCategoryController {

    private final TicketCategoryService ticketCategoryService;

    @GetMapping("/{slug}/tickets")
    public ResponseEntity<List<TicketCategoryResponse>> getPublicTicketCategories(
            @PathVariable String slug) {

        List<TicketCategoryResponse> response =
                ticketCategoryService.getPublicTicketCategories(slug);

        return ResponseEntity.ok(response);
    }
}
