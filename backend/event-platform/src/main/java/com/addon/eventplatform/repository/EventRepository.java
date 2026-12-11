package com.addon.eventplatform.repository;

import com.addon.eventplatform.entity.Event;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByOrganization_Id(Long organizationId);

    Optional<Event> findByIdAndOrganization_Id(Long eventId, Long organizationId);

    Optional<Event> findBySlugAndStatus(String slug, String status);

    List<Event> findByStatus(String status);
}