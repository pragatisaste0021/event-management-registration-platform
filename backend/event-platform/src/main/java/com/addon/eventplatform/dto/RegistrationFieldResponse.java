package com.addon.eventplatform.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistrationFieldResponse {

    private Long id;
    private String label;
    private String fieldName;
    private String fieldType;
    private boolean required;
    private String options;
    private Integer displayOrder;
}