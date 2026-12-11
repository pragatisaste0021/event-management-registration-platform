package com.addon.eventplatform.dto;

 import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LandingPageResponse {

    private Long id;
    private String heading;
    private String description;
    private String highlights;
    private String bannerImageUrl;
    private String primaryColor;
    private String secondaryColor;
    private String fontFamily;
}
