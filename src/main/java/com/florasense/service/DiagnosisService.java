package com.florasense.service;

import com.florasense.model.DiagnosisResult;
import com.florasense.model.Disease;
import com.florasense.model.Pest;
import com.florasense.model.Plant;
import com.florasense.repository.DiagnosisRepository;
import com.florasense.repository.DiagnosisRepository.SymptomOption;
import com.florasense.repository.DiseaseRepository;
import com.florasense.repository.PlantRepository;
import java.util.List;

public class DiagnosisService {
    private final DiagnosisRepository diagnosisRepository = new DiagnosisRepository();
    private final DiseaseRepository diseaseRepository = new DiseaseRepository();
    private final PlantRepository plantRepository = new PlantRepository();

    public List<SymptomOption> getAllSymptomOptions() {
        return diagnosisRepository.getAllSymptomOptions();
    }

    public List<DiagnosisResult> diagnose(String plantId, List<String> selectedSymptoms, String freeTextNotes, String envCondition) {
        Plant plant = (plantId != null && !plantId.trim().isEmpty())
                ? plantRepository.findById(plantId)
                : null;
        return diagnosisRepository.diagnose(plant, selectedSymptoms, freeTextNotes, envCondition);
    }

    public List<Pest> getAllPests() {
        return diseaseRepository.findAllPests();
    }

    public List<Disease> getAllDiseases() {
        return diseaseRepository.findAllDiseases();
    }
}
