package com.ocularai.backend.service.strategy;

import com.ocularai.backend.model.DiseaseType;
import com.ocularai.backend.model.EyeScan;

public interface DiseaseScanner {
    EyeScan scanImage(String patientId, String imageBase64);

    DiseaseType getDiseaseType();
}
