package com.ocularai.backend.controller;

import com.ocularai.backend.dto.request.EyeScanRequest;
import com.ocularai.backend.dto.response.ApiResponse;
import com.ocularai.backend.dto.response.ScanResultResponse;
import com.ocularai.backend.model.Patient;
import com.ocularai.backend.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="*")
@RequiredArgsConstructor
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Patient>> registerPatient(@RequestBody Patient patient){
        Patient savedPatient = patientService.createPatient(patient);
        return ResponseEntity.ok(new ApiResponse<>(200,"Patient registered successfully",savedPatient));
    }

    @PostMapping("/scan")
    public ResponseEntity<ApiResponse<ScanResultResponse>> perfromEyeScan(@Valid @RequestBody EyeScanRequest request){
        ScanResultResponse result=patientService.performScan(request);
        return ResponseEntity.ok(new ApiResponse<>(200,"Scan completed",result));
    }

    @GetMapping("/{patientId}/history")
    public ResponseEntity<ApiResponse<List<ScanResultResponse>>> getHostory(@PathVariable String patientId){
        List<ScanResultResponse> history=patientService.getPatientHistory(patientId);
        return ResponseEntity.ok(new ApiResponse<>(200,"History fetched",history));
    }
}
