package com.addon.eventplatform.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "event_landing_pages")
@Getter
@Setter
@NoArgsConstructor
public class EventLandingPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200)
    private String heading;

    @Column(length = 2000)
    private String description;

    @Column(length = 2000)
    private String highlights;

    private String bannerImageUrl;

    private String primaryColor;

    private String secondaryColor;

    private String fontFamily;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false, unique = true)
    private Event event;

    @Column(columnDefinition = "TEXT")
    private String sectionsJson;

}
