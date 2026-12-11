package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.CreateRegistrationFieldRequest;
import com.addon.eventplatform.dto.RegistrationFieldResponse;
import com.addon.eventplatform.service.RegistrationFormService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events/{eventId}/registration-form")
@RequiredArgsConstructor
public class RegistrationFormController {

    private final RegistrationFormService registrationFormService;

    @PostMapping("/fields")
    public ResponseEntity<RegistrationFieldResponse> addField(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateRegistrationFieldRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                registrationFormService.addField(
                        eventId,
                        request,
                        authentication.getName()
                )
        );
    }

    @GetMapping("/fields")
    public ResponseEntity<List<RegistrationFieldResponse>> getFields(
            @PathVariable Long eventId,
            Authentication authentication) {

        return ResponseEntity.ok(
                registrationFormService.getFields(
                        eventId,
                        authentication.getName()
                )
        );
    }

    @PutMapping("/fields/{fieldId}")
        public ResponseEntity<RegistrationFieldResponse> updateField(
                @PathVariable Long eventId,
                @PathVariable Long fieldId,
                @Valid @RequestBody CreateRegistrationFieldRequest request,
                Authentication authentication) {

        return ResponseEntity.ok(
                registrationFormService.updateField(
                        eventId,
                        fieldId,
                        request,
                        authentication.getName()
                )
        );
     }

     @DeleteMapping("/fields/{fieldId}")
     public ResponseEntity<Void> deleteField(
                @PathVariable Long eventId,
                @PathVariable Long fieldId,
                Authentication authentication) {

        registrationFormService.deleteField(
                eventId,
                fieldId,
                authentication.getName()
        );

        return ResponseEntity.noContent().build();
     }
}