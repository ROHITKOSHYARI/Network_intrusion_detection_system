package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String token;

    private Boolean isRevoked;

    private LocalDateTime expiresAt;

    private LocalDateTime createdAt;
}
