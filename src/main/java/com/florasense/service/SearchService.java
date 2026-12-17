package com.florasense.service;

import com.florasense.model.Plant;
import com.florasense.repository.PlantRepository;
import java.util.Arrays;
import java.util.List;

public class SearchService {
    private final PlantRepository plantRepository = new PlantRepository();

    public List<Plant> semanticSearch(String query) {
        return plantRepository.search(query);
    }

    public List<String> getExampleSemanticQueries() {
        return Arrays.asList(
            "Bunga berwarna putih",
            "Tanaman yang membutuhkan sedikit air",
            "Bunga yang cocok di tempat teduh",
            "Bunga yang memiliki aroma harum",
            "Jenis bunga mawar",
            "Bunga yang rentan terhadap kutu daun",
            "Anggrek yang memiliki warna ungu",
            "Tanaman yang membutuhkan banyak cahaya"
        );
    }
}
