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
import java.util.List;

@WebServlet(name = "PlantDetailServlet", urlPatterns = {"/plant", "/plant-detail"})
public class PlantDetailServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final CareService careService = new CareService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        Plant plant = plantService.getPlantById(id);

        if (plant != null) {
            CareGuide careGuide = careService.getCareGuideForPlant(plant);
            List<Plant> relatedPlants = plantService.getRelatedPlants(plant, 4);
            request.setAttribute("careGuide", careGuide);
            request.setAttribute("relatedPlants", relatedPlants);
        }

        request.setAttribute("plant", plant);
        request.getRequestDispatcher("/WEB-INF/views/plant-detail.jsp").forward(request, response);
    }
}
