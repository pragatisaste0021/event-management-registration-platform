package com.addon.eventplatform.repository;

   
import com.addon.eventplatform.entity.EventLandingPage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventLandingPageRepository
        extends JpaRepository<EventLandingPage, Long> {

    Optional<EventLandingPage> findByEvent_Id(Long eventId);
}
