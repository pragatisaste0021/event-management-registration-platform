package com.addon.eventplatform.mapper;


import com.addon.eventplatform.dto.RegistrationResponse;
import com.addon.eventplatform.entity.Registration;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.core.type.TypeReference;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RegistrationMapper {

    private final ObjectMapper objectMapper;

    public RegistrationResponse toResponse(Registration registration) {

        RegistrationResponse response = new RegistrationResponse();

        response.setId(registration.getId());
        response.setRegistrationNumber(registration.getRegistrationNumber());
        response.setAttendeeName(registration.getAttendeeName());
        response.setAttendeeEmail(registration.getAttendeeEmail());
        response.setEventName(registration.getEvent().getName());
        response.setTicketCategoryName(
                registration.getTicketCategory().getName()
        );
        response.setRegisteredAt(registration.getRegisteredAt());

        if (registration.getCustomFieldResponses() != null) {
            Map<String, Object> customResponses = objectMapper.readValue(
                    registration.getCustomFieldResponses(),
                    new TypeReference<Map<String, Object>>() {}
            );

            response.setCustomFieldResponses(customResponses);
        }

        return response;
    }
}