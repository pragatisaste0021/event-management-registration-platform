package com.addon.eventplatform.service;


import com.addon.eventplatform.dto.CreateRegistrationFieldRequest;
import com.addon.eventplatform.dto.RegistrationFieldResponse;

import java.util.List;

public interface RegistrationFormService {

    RegistrationFieldResponse addField(
            Long eventId,
            CreateRegistrationFieldRequest request,
            String email
    );

    List<RegistrationFieldResponse> getFields(
            Long eventId,
            String email
    );

    List<RegistrationFieldResponse> getPublicFields(String slug);

    RegistrationFieldResponse updateField(
                Long eventId,
                Long fieldId,
                CreateRegistrationFieldRequest request,
                String email
     );

     void deleteField(
                Long eventId,
                Long fieldId,
                String email
      );
}