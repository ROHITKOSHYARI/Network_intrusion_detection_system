package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "model_versions")
public class ModelVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String algorithm;

    private String filePath;

    private Double threshold;

    @Column(columnDefinition = "TEXT")
    private String metrics;

    private Boolean isActive;

    private LocalDateTime trainedAt;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "modelVersion")
    private List<Prediction> predictions;
}