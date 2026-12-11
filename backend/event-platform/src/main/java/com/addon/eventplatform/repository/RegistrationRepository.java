package com.addon.eventplatform.repository;

import com.addon.eventplatform.entity.Registration;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

        List<Registration> findByEvent_Id(Long eventId);

        List<Registration> findByEvent_IdAndAttendeeNameContainingIgnoreCase(Long eventId, String attendeeName);

        List<Registration> findByEvent_IdAndAttendeeEmailContainingIgnoreCase(Long eventId, String attendeeEmail);

        List<Registration> findByEvent_IdAndAttendeePhoneContaining(Long eventId, String attendeePhone);

        List<Registration> findByEvent_IdAndTicketCategory_Id(Long eventId, Long ticketCategoryId);
}

