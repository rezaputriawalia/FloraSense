package com.florasense.controller;

import com.florasense.config.OntologyConfig;
import com.florasense.config.OntologyLoader;
import com.florasense.service.DiagnosisService;
import com.florasense.service.PlantService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet(name = "AboutServlet", urlPatterns = {"/about"})
public class AboutServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final DiagnosisService diagnosisService = new DiagnosisService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<String, Integer> stats = OntologyLoader.getOntologyStatistics();

        request.setAttribute("ontologyNamespace", OntologyConfig.ONTOLOGY_NAMESPACE);
        request.setAttribute("ontologyFile", "Knowledge_Tanaman_Hias_Diperluas.owl");
        request.setAttribute("totalStatements", stats.getOrDefault("totalStatements", 0));
        request.setAttribute("totalClasses", stats.getOrDefault("totalClasses", 0));
        request.setAttribute("totalIndividuals", stats.getOrDefault("totalIndividuals", 0));
        request.setAttribute("totalObjectProperties", stats.getOrDefault("totalObjectProperties", 0));
        request.setAttribute("totalDatatypeProperties", stats.getOrDefault("totalDatatypeProperties", 0));
        request.setAttribute("totalPrimaryPlants", plantService.getAllPlants().size());
        request.setAttribute("categories", plantService.getAllCategories());
        request.setAttribute("pests", diagnosisService.getAllPests());
        request.setAttribute("diseases", diagnosisService.getAllDiseases());

        request.getRequestDispatcher("/WEB-INF/views/about-view.jsp").forward(request, response);
    }
}
