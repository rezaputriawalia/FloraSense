package com.florasense.service;

import com.florasense.model.Plant;
import com.florasense.repository.PlantRepository;
import java.util.List;

public class PlantService {
    private final PlantRepository plantRepository = new PlantRepository();

    public List<Plant> getAllPlants() {
        return plantRepository.findAll();
    }

    public Plant getPlantById(String id) {
        return plantRepository.findById(id);
    }

    public List<Plant> searchPlants(String keyword) {
        return plantRepository.search(keyword);
    }

    public List<Plant> getPlantsByCategory(String category) {
        return plantRepository.findByCategory(category);
    }

    public List<Plant> filterPlants(String keyword, String category, String warna,
                                    String pencahayaan, String penyiraman, String kesulitan, String sort) {
        return plantRepository.filterPlants(keyword, category, warna, pencahayaan, penyiraman, kesulitan, sort);
    }

    public List<Plant> getRelatedPlants(Plant plant, int limit) {
        return plantRepository.findRelatedPlants(plant, limit);
    }

    public List<String> getAllCategories() {
        return plantRepository.getAllCategories();
    }
}
