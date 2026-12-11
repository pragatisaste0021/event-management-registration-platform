package com.addon.eventplatform.dto;

import java.util.List;
import java.util.Map;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveLandingPageRequest {

    @Size(max = 200)
    private String heading;

    @Size(max = 2000)
    private String description;

    @Size(max = 2000)
    private String highlights;

    private String bannerImageUrl;

    private String primaryColor;

    private String secondaryColor;

    private String fontFamily;

    private List<Map<String, Object>> sections;
}
