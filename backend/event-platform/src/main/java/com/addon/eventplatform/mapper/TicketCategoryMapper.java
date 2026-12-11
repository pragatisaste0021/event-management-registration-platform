package com.addon.eventplatform.mapper;


import com.addon.eventplatform.dto.CreateTicketCategoryRequest;
import com.addon.eventplatform.dto.TicketCategoryResponse;
import com.addon.eventplatform.entity.TicketCategory;
import org.springframework.stereotype.Component;

@Component
public class TicketCategoryMapper {

    public TicketCategory toEntity(CreateTicketCategoryRequest request) {

        TicketCategory ticketCategory = new TicketCategory();

        ticketCategory.setName(request.getName());
        ticketCategory.setDescription(request.getDescription());
        ticketCategory.setPrice(request.getPrice());
        ticketCategory.setTotalQuantity(request.getTotalQuantity());
        ticketCategory.setAvailableQuantity(request.getTotalQuantity());
        ticketCategory.setRegistrationStartDate(request.getRegistrationStartDate());
        ticketCategory.setRegistrationEndDate(request.getRegistrationEndDate());

        return ticketCategory;
    }

    public TicketCategoryResponse toResponse(TicketCategory ticketCategory) {

        TicketCategoryResponse response = new TicketCategoryResponse();

        response.setId(ticketCategory.getId());
        response.setName(ticketCategory.getName());
        response.setDescription(ticketCategory.getDescription());
        response.setPrice(ticketCategory.getPrice());
        response.setTotalQuantity(ticketCategory.getTotalQuantity());
        response.setAvailableQuantity(ticketCategory.getAvailableQuantity());
        response.setRegistrationStartDate(ticketCategory.getRegistrationStartDate());
        response.setRegistrationEndDate(ticketCategory.getRegistrationEndDate());

        return response;
    }
}
