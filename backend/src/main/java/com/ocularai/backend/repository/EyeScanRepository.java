package com.ocularai.backend.repository;

import com.ocularai.backend.model.EyeScan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EyeScanRepository extends MongoRepository<EyeScan, String> {
    List<EyeScan> findByPatientId(String patientId);
}
