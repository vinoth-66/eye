package com.ocularai.backend.dto.request;

import com.ocularai.backend.model.DiseaseType;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Data
public class EyeScanRequest {

    @NotNull(message ="Patient ID is required")
    private String patientId;

    @NotNull(message = "Image of our eye is required")
    private String imageBase64;

    @NotNull(message = "Disease type must be specified")
    private DiseaseType diseaseType;
}
