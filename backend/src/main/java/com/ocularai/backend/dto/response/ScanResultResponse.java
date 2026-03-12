package com.ocularai.backend.dto.response;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ScanResultResponse {
    private String scanId;
    private String diseaseName;
    private double riskScore;
    private String severityLevel;
    private String aiDietRecommendation;
    private LocalDateTime scannedAt;
}
