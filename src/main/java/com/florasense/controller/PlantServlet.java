package com.florasense.controller;

import com.florasense.model.Plant;
import com.florasense.service.PlantService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "PlantServlet", urlPatterns = {"/plants"})
public class PlantServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("q");
        String category = request.getParameter("category");
        String warna = request.getParameter("warna");
        String pencahayaan = request.getParameter("pencahayaan");
        String penyiraman = request.getParameter("penyiraman");
        String kesulitan = request.getParameter("kesulitan");
        String sort = request.getParameter("sort");

        List<Plant> plants = plantService.filterPlants(
                keyword, category, warna, pencahayaan, penyiraman, kesulitan, sort);

        request.setAttribute("plants", plants);
        request.setAttribute("totalAllPlants", plantService.getAllPlants().size());
        request.setAttribute("categories", plantService.getAllCategories());
        request.setAttribute("keyword", keyword != null ? keyword : "");
        request.setAttribute("selectedCategory", category != null ? category : "");
        request.setAttribute("selectedWarna", warna != null ? warna : "");
        request.setAttribute("selectedPencahayaan", pencahayaan != null ? pencahayaan : "");
        request.setAttribute("selectedPenyiraman", penyiraman != null ? penyiraman : "");
        request.setAttribute("selectedKesulitan", kesulitan != null ? kesulitan : "");
        request.setAttribute("selectedSort", sort != null ? sort : "category");

        request.getRequestDispatcher("/WEB-INF/views/explore.jsp").forward(request, response);
    }
}
