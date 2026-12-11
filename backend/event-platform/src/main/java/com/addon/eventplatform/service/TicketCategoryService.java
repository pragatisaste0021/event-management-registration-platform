package com.addon.eventplatform.service;

import com.addon.eventplatform.dto.CreateTicketCategoryRequest;
import com.addon.eventplatform.dto.TicketCategoryResponse;

import java.util.List;

public interface TicketCategoryService {

    TicketCategoryResponse createTicketCategory(
            Long eventId,
            CreateTicketCategoryRequest request,
            String email
    );

    List<TicketCategoryResponse> getTicketCategories(
            Long eventId,
            String email
    );

    List<TicketCategoryResponse> getPublicTicketCategories(String slug);
}
