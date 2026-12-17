package com.florasense.controller;

import com.florasense.config.OntologyLoader;
import com.florasense.model.Plant;
import com.florasense.service.PlantService;
import com.florasense.service.SearchService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final SearchService searchService = new SearchService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<String, Integer> stats = OntologyLoader.getOntologyStatistics();
        List<Plant> allPlants = plantService.getAllPlants();

        // Select 6 diverse featured plants across categories from the ontology
        List<String> featuredIds = Arrays.asList(
            "AnggrekBulan",
            "AnthuriumClarinervium",
            "DamaskRose",
            "KrisanDekoratif",
            "OrientalLily",
            "AlpiniaPurpurata"
        );
        List<Plant> featuredPlants = new ArrayList<>();
        for (String fid : featuredIds) {
            Plant p = plantService.getPlantById(fid);
            if (p != null) {
                featuredPlants.add(p);
            }
        }
        if (featuredPlants.isEmpty() && !allPlants.isEmpty()) {
            featuredPlants = allPlants.subList(0, Math.min(6, allPlants.size()));
        }

        request.setAttribute("ontologyLoaded", true);
        request.setAttribute("totalStatements", stats.getOrDefault("totalStatements", 0));
        request.setAttribute("totalClasses", stats.getOrDefault("totalClasses", 0));
        request.setAttribute("totalIndividuals", stats.getOrDefault("totalIndividuals", 0));
        request.setAttribute("totalPlants", allPlants.size());
        request.setAttribute("featuredPlants", featuredPlants);
        request.setAttribute("categories", plantService.getAllCategories());
        request.setAttribute("exampleQueries", searchService.getExampleSemanticQueries());

        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}
