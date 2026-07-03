package com.rohit.intrusion_detection.entity;

import com.rohit.intrusion_detection.Enum.AlertSeverity;
import com.rohit.intrusion_detection.Enum.AlertStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "prediction_id")
    private Prediction prediction;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private AlertSeverity severity;

    @Enumerated(EnumType.STRING)
    private AlertStatus status;

    private String message;

    private LocalDateTime triggeredAt;

    private LocalDateTime resolvedAt;
}
