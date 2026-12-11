package com.addon.eventplatform.repository;


import com.addon.eventplatform.entity.RegistrationFormField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationFormFieldRepository
        extends JpaRepository<RegistrationFormField, Long> {

    List<RegistrationFormField> findByEvent_IdOrderByDisplayOrderAsc(Long eventId);

    Optional<RegistrationFormField> findByIdAndEvent_Id(
            Long fieldId,
            Long eventId
    );
}