package com.florasense.controller;

import com.florasense.model.CareGuide;
import com.florasense.model.Plant;
import com.florasense.service.CareService;
import com.florasense.service.PlantService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet(name = "CareServlet", urlPatterns = {"/care"})
public class CareServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final CareService careService = new CareService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Plant> allPlants = plantService.getAllPlants();
        String selectedId = request.getParameter("id");
        if (selectedId == null || selectedId.trim().isEmpty()) {
            selectedId = request.getParameter("plant");
        }

        Plant selectedPlant = null;
        if (selectedId != null && !selectedId.trim().isEmpty()) {
            selectedPlant = plantService.getPlantById(selectedId);
        }
        if (selectedPlant == null) {
            selectedPlant = plantService.getPlantById("AnggrekBulan");
        }
        if (selectedPlant == null && !allPlants.isEmpty()) {
            selectedPlant = allPlants.get(0);
        }

        CareGuide careGuide = careService.getCareGuideForPlant(selectedPlant);

        // Quick pills for popular ontology plants across different care regimes
        List<String> quickIds = Arrays.asList(
            "AnggrekBulan",
            "AnthuriumClarinervium",
            "HybridTeaRose",
            "KrisanDekoratif",
            "EasterLily",
            "SedapMalamGanda",
            "AlpiniaSanderae",
            "GerberaStandard"
        );
        List<Plant> quickPlants = new ArrayList<>();
        for (String qid : quickIds) {
            Plant qp = plantService.getPlantById(qid);
            if (qp != null) {
                quickPlants.add(qp);
            }
        }

        request.setAttribute("allPlants", allPlants);
        request.setAttribute("quickPlants", quickPlants);
        request.setAttribute("selectedPlant", selectedPlant);
        request.setAttribute("careGuide", careGuide);

        request.getRequestDispatcher("/WEB-INF/views/care-view.jsp").forward(request, response);
    }
}
