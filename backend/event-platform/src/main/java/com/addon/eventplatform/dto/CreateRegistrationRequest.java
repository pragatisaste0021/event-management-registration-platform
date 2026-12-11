package com.addon.eventplatform.dto;


import java.util.Map;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRegistrationRequest {

    @NotBlank
    @Size(max = 150)
    private String attendeeName;

    @NotBlank
    @Email
    @Size(max = 150)
    private String attendeeEmail;

    @Size(max = 20)
    private String attendeePhone;

    private Map<String, Object> customFieldResponses;
}
