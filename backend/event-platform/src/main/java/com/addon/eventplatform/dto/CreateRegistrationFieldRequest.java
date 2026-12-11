package com.addon.eventplatform.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRegistrationFieldRequest {

    @NotBlank
    @Size(max = 150)
    private String label;

    @NotBlank
    @Size(max = 100)
    private String fieldName;

    @NotBlank
    private String fieldType;

    @NotNull
    private Boolean required;

    private String options;

    @NotNull
    private Integer displayOrder;
}
