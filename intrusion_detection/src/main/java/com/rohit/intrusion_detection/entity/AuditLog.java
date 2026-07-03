package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String action;

    private String resource;

    private String ipAddress;

    @Column(columnDefinition = "TEXT")
    private String details;

    private LocalDateTime createdAt;
}
