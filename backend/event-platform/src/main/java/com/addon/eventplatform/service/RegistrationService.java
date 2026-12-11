package com.addon.eventplatform.service;


import java.util.List;

import com.addon.eventplatform.dto.CreateRegistrationRequest;
import com.addon.eventplatform.dto.RegistrationResponse;

public interface RegistrationService {

    RegistrationResponse registerForEvent(
            String slug,
            Long ticketCategoryId,
            CreateRegistrationRequest request
    );

    List<RegistrationResponse> getEventRegistrations(
            Long eventId,
            String email
    );

    List<RegistrationResponse> searchRegistrations(
        Long eventId,
        String attendeeName,
        String email
    );

    List<RegistrationResponse> searchRegistrationsByEmail(
        Long eventId,
        String attendeeEmail,
        String email
    );

    List<RegistrationResponse> searchRegistrationsByPhone(
        Long eventId,
        String attendeePhone,
        String email
    );

    List<RegistrationResponse> getRegistrationsByTicketCategory(
        Long eventId,
        Long ticketCategoryId,
        String email
    );
}