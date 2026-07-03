package com.rohit.intrusion_detection.entity;

import jakarta.persistence.*;
import java.util.List;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "traffic_logs")
public class TrafficLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String srcIp;

    private String dstIp;

    private Integer srcPort;

    private Integer dstPort;

    private String protocol;

    private Double duration;

    private Integer totalBytes;

    private Integer totalPackets;

    private String flags;

    private LocalDateTime capturedAt;

    @OneToMany(mappedBy = "trafficLog")
    private List<Prediction> predictions;
}
