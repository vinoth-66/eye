package com.ocularai.backend.service.strategy;

import com.ocularai.backend.model.DiseaseType;
import com.ocularai.backend.model.EyeScan;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class CholesterolScannerImpl implements DiseaseScanner {

    @Override
    public EyeScan scanImage(String patientId, String imageBase64) {

        // 1. Point to the NEW Cholesterol Python Endpoint
        RestTemplate restTemplate = new RestTemplate();
        String pythonApiUrl = "http://localhost:8000/predict/cholesterol";

        // 2. Put the image in a package
        Map<String, String> request = new HashMap<>();
        request.put("image_base64", imageBase64);

        try {
            // 3. Throw the package to Python and catch the result!
            ResponseEntity<Map> response = restTemplate.postForEntity(pythonApiUrl, request, Map.class);
            Map<String, Object> pythonResult = response.getBody();

            // 4. Build the final Database object
            return EyeScan.builder()
                    .patientId(patientId)
                    .diseaseType(DiseaseType.CHOLESTEROL)
                    .riskScore(Double.parseDouble(pythonResult.get("riskScore").toString()))
                    .severityLevel(pythonResult.get("severityLevel").toString())
                    .aiDietRecommendation(pythonResult.get("aiDietRecommendation").toString())
                    .scannedAt(LocalDateTime.now())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Python AI is unreachable for Cholesterol: " + e.getMessage());
        }
    }

    @Override
    public DiseaseType getDiseaseType() {
        return DiseaseType.CHOLESTEROL; // Must match your Enum!
    }
}