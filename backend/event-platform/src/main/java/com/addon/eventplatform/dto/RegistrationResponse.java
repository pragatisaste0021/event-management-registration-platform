package com.addon.eventplatform.dto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class RegistrationResponse {

    private Long id;
    private String registrationNumber;
    private String attendeeName;
    private String attendeeEmail;
    private String eventName;
    private String ticketCategoryName;
    private LocalDateTime registeredAt;

    private Map<String, Object> customFieldResponses;
}