package com.ocularai.backend.service;

import com.ocularai.backend.dto.request.EyeScanRequest;
import com.ocularai.backend.dto.response.ScanResultResponse;
import com.ocularai.backend.model.Patient;
import jakarta.validation.Valid;

import java.util.List;

public interface PatientService {
    Patient createPatient(Patient patient);

    ScanResultResponse performScan(EyeScanRequest request);

    List<ScanResultResponse> getPatientHistory(String patientId);
}
