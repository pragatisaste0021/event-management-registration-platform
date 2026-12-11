package com.addon.eventplatform.mapper;


import com.addon.eventplatform.dto.CreateRegistrationFieldRequest;
import com.addon.eventplatform.dto.RegistrationFieldResponse;
import com.addon.eventplatform.entity.RegistrationFormField;

import org.springframework.stereotype.Component;

@Component
public class RegistrationFieldMapper {

    public RegistrationFormField toEntity(
            CreateRegistrationFieldRequest request) {

        RegistrationFormField field = new RegistrationFormField();

        field.setLabel(request.getLabel());
        field.setFieldName(request.getFieldName());
        field.setFieldType(request.getFieldType());
        field.setRequired(request.getRequired());
        field.setOptions(request.getOptions());
        field.setDisplayOrder(request.getDisplayOrder());

        return field;
    }

    public void updateEntity(
        CreateRegistrationFieldRequest request,
        RegistrationFormField field) {

        field.setLabel(request.getLabel());
        field.setFieldName(request.getFieldName());
        field.setFieldType(request.getFieldType());
        field.setRequired(request.getRequired());
        field.setOptions(request.getOptions());
        field.setDisplayOrder(request.getDisplayOrder());
    }

    public RegistrationFieldResponse toResponse(
            RegistrationFormField field) {

        RegistrationFieldResponse response =
                new RegistrationFieldResponse();

        response.setId(field.getId());
        response.setLabel(field.getLabel());
        response.setFieldName(field.getFieldName());
        response.setFieldType(field.getFieldType());
        response.setRequired(field.isRequired());
        response.setOptions(field.getOptions());
        response.setDisplayOrder(field.getDisplayOrder());

        return response;
    }
}