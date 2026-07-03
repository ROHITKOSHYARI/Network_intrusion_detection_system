package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "predictions")
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "log_id")
    private TrafficLog trafficLog;

    @ManyToOne
    @JoinColumn(name = "model_version_id")
    private ModelVersion modelVersion;

    private String label;

    private Double anomalyScore;

    private Double reconstructionError;

    @Column(columnDefinition = "TEXT")
    private String topFeatures;

    private LocalDateTime predictedAt;

    @OneToMany(mappedBy = "prediction")
    private List<Alert> alerts;
}
