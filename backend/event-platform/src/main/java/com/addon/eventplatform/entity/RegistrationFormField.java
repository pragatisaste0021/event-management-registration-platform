package com.addon.eventplatform.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "registration_form_fields")
@Getter
@Setter
@NoArgsConstructor
public class RegistrationFormField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String label;

    @Column(nullable = false, length = 100)
    private String fieldName;

    @Column(nullable = false, length = 50)
    private String fieldType;

    private boolean required;

    @Column(columnDefinition = "TEXT")
    private String options;

    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}
