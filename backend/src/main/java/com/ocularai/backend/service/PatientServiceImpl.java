package com.ocularai.backend.service;

import com.ocularai.backend.dto.request.EyeScanRequest;
import com.ocularai.backend.dto.response.ScanResultResponse;
import com.ocularai.backend.model.DiseaseType;
import com.ocularai.backend.model.EyeScan;
import com.ocularai.backend.model.Patient;
import com.ocularai.backend.repository.EyeScanRepository;
import com.ocularai.backend.repository.PatientRepository;
import com.ocularai.backend.service.strategy.DiseaseScanner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PatientServiceImpl implements PatientService{
    private final PatientRepository patientRepository;
    private final EyeScanRepository eyeScanRepository;

    private final Map<DiseaseType, DiseaseScanner> scanners;

    public PatientServiceImpl(PatientRepository patientRepository,
                              EyeScanRepository eyeScanRepository,
                              List<DiseaseScanner> scannerList) {
        this.patientRepository = patientRepository;
        this.eyeScanRepository = eyeScanRepository;

        // NO STREAMS: We create an empty HashMap and loop through the list manually
        this.scanners = new HashMap<>();
        for (DiseaseScanner scanner : scannerList) {
            this.scanners.put(scanner.getDiseaseType(), scanner);
        }
    }
    @Override
    public Patient createPatient(Patient patient) {
        patient.setRegisteredAt(LocalDateTime.now());
        return patientRepository.save(patient);
    }

    @Override
    public ScanResultResponse performScan(EyeScanRequest request){
        DiseaseScanner scanner = scanners.get(request.getDiseaseType());

        if (scanner == null) {
            throw new IllegalArgumentException("No scanner found for: " + request.getDiseaseType());
        }

        EyeScan scanResult = scanner.scanImage(request.getPatientId(), request.getImageBase64());
        EyeScan savedScan = eyeScanRepository.save(scanResult);

        return ScanResultResponse.builder()
                .scanId(savedScan.getId())
                .diseaseName(savedScan.getDiseaseType().name())
                .riskScore(savedScan.getRiskScore())
                .severityLevel(savedScan.getSeverityLevel())
                .aiDietRecommendation(savedScan.getAiDietRecommendation())
                .scannedAt(savedScan.getScannedAt())
                .build();
    }

    @Override
    public List<ScanResultResponse> getPatientHistory(String patientId){
        List<EyeScan> rawScans = eyeScanRepository.findByPatientId(patientId);

        List<ScanResultResponse> responseList = new ArrayList<>();

        for(EyeScan scan: rawScans){
            ScanResultResponse cleanDto = ScanResultResponse.builder()
                    .scanId(scan.getId())
                    .diseaseName(scan.getDiseaseType().name())
                    .riskScore(scan.getRiskScore())
                    .severityLevel(scan.getSeverityLevel())
                    .aiDietRecommendation(scan.getAiDietRecommendation())
                    .scannedAt(scan.getScannedAt())
                    .build();

            responseList.add(cleanDto);
        }
        return responseList;
    }
}
