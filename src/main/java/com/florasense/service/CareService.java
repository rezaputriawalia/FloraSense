package com.florasense.service;

import com.florasense.model.CareGuide;
import com.florasense.model.Plant;
import com.florasense.repository.CareRepository;
import com.florasense.repository.PlantRepository;

public class CareService {
    private final CareRepository careRepository = new CareRepository();
    private final PlantRepository plantRepository = new PlantRepository();

    public CareGuide getCareGuideForPlant(String plantId) {
        Plant plant = plantRepository.findById(plantId);
        if (plant == null) {
            return null;
        }
        return careRepository.findCareGuideByPlant(plant);
    }

    public CareGuide getCareGuideForPlant(Plant plant) {
        return careRepository.findCareGuideByPlant(plant);
    }
}
