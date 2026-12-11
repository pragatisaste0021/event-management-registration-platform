package com.addon.eventplatform.repository;


import com.addon.eventplatform.entity.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketCategoryRepository
        extends JpaRepository<TicketCategory, Long> {

    List<TicketCategory> findByEvent_Id(Long eventId);
}
