package com.addon.eventplatform.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
@Getter
@Setter
@NoArgsConstructor
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @Column(nullable = false, length = 150)
    private String attendeeName;

    @Column(nullable = false, length = 150)
    private String attendeeEmail;

    @Column(length = 20)
    private String attendeePhone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_category_id", nullable = false)
    private TicketCategory ticketCategory;

    private LocalDateTime registeredAt;

    @Column(columnDefinition = "TEXT")
    private String customFieldResponses;

    @PrePersist
    public void onCreate() {
        registeredAt = LocalDateTime.now();
    }
}
