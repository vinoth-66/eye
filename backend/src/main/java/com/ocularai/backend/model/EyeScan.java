package com.ocularai.backend.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "eye_scan")
public class EyeScan {

    @Id
    private String id;

    private String patientId;
    private DiseaseType diseaseType;
    private double riskScore;
    private String severityLevel;
    private String aiDietRecommendation;
    private LocalDateTime scannedAt;


}
