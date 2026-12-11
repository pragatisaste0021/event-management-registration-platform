package com.addon.eventplatform.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateEventRequest {

    @NotBlank
    @Size(max = 200)
    private String name;

    @Size(max = 2000)
    private String description;

    @NotBlank
    @Size(max = 100)
    private String category;

    @NotNull
    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    private String venue;

    private String location;

    @NotBlank
    private String eventMode;

    private String organizerName;

    @Email
    private String contactEmail;

    private String bannerUrl;
}

