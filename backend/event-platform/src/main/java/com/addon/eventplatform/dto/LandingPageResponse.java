package com.addon.eventplatform.dto;

 import java.util.List;
import java.util.Map;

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

    private List<Map<String, Object>> sections;
}
