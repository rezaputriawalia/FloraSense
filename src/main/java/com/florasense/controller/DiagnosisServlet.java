package com.florasense.controller;

import com.florasense.model.DiagnosisResult;
import com.florasense.model.Plant;
import com.florasense.service.DiagnosisService;
import com.florasense.service.PlantService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@WebServlet(name = "DiagnosisServlet", urlPatterns = {"/diagnosis"})
public class DiagnosisServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final DiagnosisService diagnosisService = new DiagnosisService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processDiagnosisRequest(request, response, false);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processDiagnosisRequest(request, response, true);
    }

    private void processDiagnosisRequest(HttpServletRequest request, HttpServletResponse response, boolean isPost)
            throws ServletException, IOException {
        List<Plant> allPlants = plantService.getAllPlants();
        String plantId = request.getParameter("plant");
        if (plantId == null || plantId.trim().isEmpty()) {
            plantId = request.getParameter("id");
        }

        Plant selectedPlant = null;
        if (plantId != null && !plantId.trim().isEmpty()) {
            selectedPlant = plantService.getPlantById(plantId);
        }
        if (selectedPlant == null) {
            selectedPlant = plantService.getPlantById("AnggrekBulan");
        }
        if (selectedPlant == null && !allPlants.isEmpty()) {
            selectedPlant = allPlants.get(0);
        }

        String[] symptomsParam = request.getParameterValues("symptoms");
        List<String> selectedSymptoms = symptomsParam != null
                ? new ArrayList<>(Arrays.asList(symptomsParam))
                : new ArrayList<>();
        Set<String> selectedSymptomSet = new LinkedHashSet<>(selectedSymptoms);

        String notes = request.getParameter("notes");
        String envCondition = request.getParameter("env");

        boolean hasDiagnosisInput = isPost
                || !selectedSymptoms.isEmpty()
                || (notes != null && !notes.trim().isEmpty());

        List<DiagnosisResult> diagnosisResults = Collections.emptyList();
        String statusMessage = null;

        if (hasDiagnosisInput) {
            if (selectedSymptoms.isEmpty() && (notes == null || notes.trim().isEmpty())) {
                statusMessage = "Silakan pilih minimal satu gejala visual pada bagian tanaman atau tuliskan deskripsi gejala untuk dianalisis terhadap ontologi.";
            } else {
                diagnosisResults = diagnosisService.diagnose(
                        selectedPlant != null ? selectedPlant.getId() : null,
                        selectedSymptoms,
                        notes,
                        envCondition
                );
                if (diagnosisResults.isEmpty()) {
                    statusMessage = "Berdasarkan data ontologi yang tersedia, gejala yang dimasukkan belum cukup spesifik untuk menentukan hama atau penyakit secara memadai. Silakan pilih gejala yang sesuai dengan kondisi daun, bunga, batang, atau akar.";
                }
            }
        }

        request.setAttribute("allPlants", allPlants);
        request.setAttribute("selectedPlant", selectedPlant);
        request.setAttribute("symptomOptions", diagnosisService.getAllSymptomOptions());
        request.setAttribute("selectedSymptomSet", selectedSymptomSet);
        request.setAttribute("notes", notes != null ? notes : "");
        request.setAttribute("envCondition", envCondition != null ? envCondition : "");
        request.setAttribute("hasDiagnosisInput", hasDiagnosisInput);
        request.setAttribute("diagnosisResults", diagnosisResults);
        request.setAttribute("statusMessage", statusMessage);
        request.setAttribute("allPests", diagnosisService.getAllPests());
        request.setAttribute("allDiseases", diagnosisService.getAllDiseases());

        request.getRequestDispatcher("/WEB-INF/views/diagnosis-view.jsp").forward(request, response);
    }
}
