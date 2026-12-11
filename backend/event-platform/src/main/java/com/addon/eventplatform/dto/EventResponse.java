package com.addon.eventplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class EventResponse {

    private Long id;
    private String name;
    private String description;
    private String category;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String venue;
    private String location;
    private String eventMode;
    private String organizerName;
    private String contactEmail;
    private String bannerUrl;
    private String status;
    private String slug;
}
