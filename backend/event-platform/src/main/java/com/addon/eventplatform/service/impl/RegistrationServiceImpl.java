package com.addon.eventplatform.service.impl;


import com.addon.eventplatform.dto.CreateRegistrationRequest;
import com.addon.eventplatform.dto.RegistrationResponse;
import com.addon.eventplatform.entity.Event;
import com.addon.eventplatform.entity.Registration;
import com.addon.eventplatform.entity.TicketCategory;
import com.addon.eventplatform.exception.BadRequestException;
import com.addon.eventplatform.exception.ResourceNotFoundException;
import com.addon.eventplatform.mapper.RegistrationMapper;
import com.addon.eventplatform.repository.EventRepository;
import com.addon.eventplatform.repository.RegistrationRepository;
import com.addon.eventplatform.repository.TicketCategoryRepository;
import com.addon.eventplatform.service.RegistrationService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.addon.eventplatform.repository.OrganizationRepository;
import com.addon.eventplatform.repository.RegistrationFormFieldRepository;

import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final EventRepository eventRepository;
    private final TicketCategoryRepository ticketCategoryRepository;
    private final RegistrationRepository registrationRepository;
    private final RegistrationMapper registrationMapper;
    private final RegistrationFormFieldRepository registrationFormFieldRepository;

    private final EmailService emailService;

    private final OrganizationRepository organizationRepository;

    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public RegistrationResponse registerForEvent(
            String slug,
            Long ticketCategoryId,
            CreateRegistrationRequest request) {

        Event event = eventRepository
                .findBySlugAndStatus(slug, "PUBLISHED")
                .orElseThrow(() ->
                        new ResourceNotFoundException("Published event not found"));

        TicketCategory ticketCategory = ticketCategoryRepository
                .findById(ticketCategoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Ticket category not found"));

        if (!ticketCategory.getEvent().getId().equals(event.getId())) {
            throw new BadRequestException("Ticket category does not belong to this event");
        }

        LocalDateTime now = LocalDateTime.now();

        if (ticketCategory.getRegistrationStartDate() != null
                && now.isBefore(ticketCategory.getRegistrationStartDate())) {
            throw new BadRequestException("Registration has not started yet");
        }

        if (ticketCategory.getRegistrationEndDate() != null
                && now.isAfter(ticketCategory.getRegistrationEndDate())) {
            throw new BadRequestException("Registration has ended");
        }

        if (ticketCategory.getAvailableQuantity() <= 0) {
            throw new BadRequestException("No tickets available");
        }

        // Validating Custom Registration Fields

        var formFields = registrationFormFieldRepository
        .findByEvent_IdOrderByDisplayOrderAsc(event.getId());

        Map<String, Object> responses = request.getCustomFieldResponses();

        for (var field : formFields) {

                Object answer = responses == null
                        ? null
                        : responses.get(field.getFieldName());

                if (field.isRequired()
                        && (answer == null || answer.toString().isBlank())) {

                        throw new BadRequestException(
                                field.getLabel() + " is required"
                        );
                }
        }

        if (responses != null) {
                for (String submittedFieldName : responses.keySet()) {

                        boolean fieldExists = formFields.stream()
                                .anyMatch(field ->
                                        field.getFieldName().equals(submittedFieldName));

                        if (!fieldExists) {
                                throw new BadRequestException(
                                        "Invalid registration field: " + submittedFieldName
                                );
                        }
                }
        }

        Registration registration = new Registration();

        registration.setRegistrationNumber(
                "REG-" + UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase()
        );
        registration.setAttendeeName(request.getAttendeeName());
        registration.setAttendeeEmail(request.getAttendeeEmail());
        registration.setAttendeePhone(request.getAttendeePhone());
        registration.setEvent(event);
        registration.setTicketCategory(ticketCategory);

        if (request.getCustomFieldResponses() != null) {
            registration.setCustomFieldResponses(
                    objectMapper.writeValueAsString(
                            request.getCustomFieldResponses()
                    )
            );
        }

        ticketCategory.setAvailableQuantity(
                ticketCategory.getAvailableQuantity() - 1
        );

        registrationRepository.save(registration);

        try {
                emailService.sendRegistrationConfirmation(
                        registration.getAttendeeName(),
                        registration.getAttendeeEmail(),
                        event.getName(),
                        registration.getRegistrationNumber(),
                        ticketCategory.getName()
                );
                } catch (Exception e) {
                System.err.println(
                        "Registration email could not be sent: " + e.getMessage()
                );
                }

                return registrationMapper.toResponse(registration);
        }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> getEventRegistrations(
        Long eventId, String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return registrationRepository.findByEvent_Id(event.getId())
                .stream()
                .map(registrationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> searchRegistrations(
            Long eventId,
            String attendeeName,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return registrationRepository
                .findByEvent_IdAndAttendeeNameContainingIgnoreCase(
                        event.getId(), attendeeName)
                .stream()
                .map(registrationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> searchRegistrationsByEmail(
            Long eventId,
            String attendeeEmail,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return registrationRepository
                .findByEvent_IdAndAttendeeEmailContainingIgnoreCase(
                        event.getId(), attendeeEmail)
                .stream()
                .map(registrationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> searchRegistrationsByPhone(
            Long eventId,
            String attendeePhone,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return registrationRepository
                .findByEvent_IdAndAttendeePhoneContaining(
                        event.getId(), attendeePhone)
                .stream()
                .map(registrationMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> getRegistrationsByTicketCategory(
            Long eventId,
            Long ticketCategoryId,
            String email) {

        var organization = organizationRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Organization not found"));

        Event event = eventRepository
                .findByIdAndOrganization_Id(eventId, organization.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        return registrationRepository
                .findByEvent_IdAndTicketCategory_Id(
                        event.getId(), ticketCategoryId)
                .stream()
                .map(registrationMapper::toResponse)
                .toList();
    }
}