package com.addon.eventplatform.service.impl;


import com.addon.eventplatform.dto.CreateRegistrationFieldRequest;
import com.addon.eventplatform.dto.RegistrationFieldResponse;
import com.addon.eventplatform.entity.Event;
import com.addon.eventplatform.entity.RegistrationFormField;
import com.addon.eventplatform.exception.ResourceNotFoundException;
import com.addon.eventplatform.mapper.RegistrationFieldMapper;
import com.addon.eventplatform.repository.EventRepository;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.repository.RegistrationFormFieldRepository;
import com.addon.eventplatform.service.RegistrationFormService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationFormServiceImpl implements RegistrationFormService {

    private final RegistrationFormFieldRepository fieldRepository;
    private final EventRepository eventRepository;
    private final OrganizationRepository organizationRepository;
    private final RegistrationFieldMapper fieldMapper;

    @Override
    @Transactional
    public RegistrationFieldResponse addField(
            Long eventId,
            CreateRegistrationFieldRequest request,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        RegistrationFormField field = fieldMapper.toEntity(request);
        field.setEvent(event);

        RegistrationFormField savedField = fieldRepository.save(field);

        return fieldMapper.toResponse(savedField);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationFieldResponse> getFields(
            Long eventId,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        eventRepository.findByIdAndOrganization_Id(
                eventId, organization.getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Event not found"));

        return fieldRepository.findByEvent_IdOrderByDisplayOrderAsc(eventId)
                .stream()
                .map(fieldMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public RegistrationFieldResponse updateField(
                Long eventId,
                Long fieldId,
                CreateRegistrationFieldRequest request,
                String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        eventRepository.findByIdAndOrganization_Id(
                eventId, organization.getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Event not found"));

        RegistrationFormField field = fieldRepository
                .findByIdAndEvent_Id(fieldId, eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration field not found"));

        fieldMapper.updateEntity(request, field);

        RegistrationFormField updatedField = fieldRepository.save(field);

        return fieldMapper.toResponse(updatedField);
     }

     @Override
     @Transactional
     public void deleteField(
                Long eventId,
                Long fieldId,
                String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        eventRepository.findByIdAndOrganization_Id(
                eventId, organization.getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Event not found"));

        RegistrationFormField field = fieldRepository
                .findByIdAndEvent_Id(fieldId, eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Registration field not found"));

        fieldRepository.delete(field);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationFieldResponse> getPublicFields(String slug) {

        Event event = eventRepository.findBySlugAndStatus(slug, "PUBLISHED")
                .orElseThrow(() ->
                        new ResourceNotFoundException("Published event not found"));

        return fieldRepository
                .findByEvent_IdOrderByDisplayOrderAsc(event.getId())
                .stream()
                .map(fieldMapper::toResponse)
                .toList();
    }
}