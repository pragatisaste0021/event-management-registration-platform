package com.addon.eventplatform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false)
    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    private String venue;

    private String location;

    // ONLINE or OFFLINE
    @Column(nullable = false)
    private String eventMode;

    private String organizerName;

    private String contactEmail;

    private String bannerUrl;

    // DRAFT, PUBLISHED, or CLOSED
    @Column(nullable = false)
    private String status = "DRAFT";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    private LocalDateTime createdAt;

    @Column(unique = true, length = 250)
    private String slug;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}