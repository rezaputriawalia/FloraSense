package com.florasense.controller;

import com.florasense.model.Plant;
import com.florasense.service.PlantService;
import com.florasense.service.SearchService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "SearchServlet", urlPatterns = {"/search"})
public class SearchServlet extends HttpServlet {

    private final PlantService plantService = new PlantService();
    private final SearchService searchService = new SearchService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String query = request.getParameter("q");
        String category = request.getParameter("category");

        List<Plant> results;
        if (category != null && !category.trim().isEmpty()) {
            results = plantService.filterPlants(query, category, null, null, null, null, null);
        } else {
            results = searchService.semanticSearch(query);
        }

        request.setAttribute("query", query != null ? query : "");
        request.setAttribute("selectedCategory", category != null ? category : "");
        request.setAttribute("categories", plantService.getAllCategories());
        request.setAttribute("exampleQueries", searchService.getExampleSemanticQueries());
        request.setAttribute("results", results);
        request.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(request, response);
    }
}
