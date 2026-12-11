package com.addon.eventplatform.controller;


import com.addon.eventplatform.dto.RegistrationFieldResponse;
import com.addon.eventplatform.service.RegistrationFormService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/events")
@RequiredArgsConstructor
public class PublicRegistrationFormController {

    private final RegistrationFormService registrationFormService;

    @GetMapping("/{slug}/registration-form")
    public ResponseEntity<List<RegistrationFieldResponse>> getPublicFields(
            @PathVariable String slug) {

        return ResponseEntity.ok(
                registrationFormService.getPublicFields(slug)
        );
    }
}