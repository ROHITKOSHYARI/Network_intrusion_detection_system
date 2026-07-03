package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "settings")
public class Settings {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String key;

    private String value;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime updatedAt;
}
