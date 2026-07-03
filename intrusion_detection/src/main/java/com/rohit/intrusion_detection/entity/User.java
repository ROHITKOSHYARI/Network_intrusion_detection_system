package com.rohit.intrusion_detection.entity;

import com.rohit.intrusion_detection.Enum.Role;
import jakarta.persistence.*;
import org.hibernate.annotations.Audited;
import org.hibernate.audit.AuditLog;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Audited.Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String username;

    @Column(unique = true)
    private String email;

    private String hashedPassword;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean isActive;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user")
    private List<RefreshToken> refreshTokens;

    @OneToMany(mappedBy = "user")
    private List<Alert> alerts;

    @OneToMany(mappedBy = "user")
    private List<AuditLog> auditLogs;
}