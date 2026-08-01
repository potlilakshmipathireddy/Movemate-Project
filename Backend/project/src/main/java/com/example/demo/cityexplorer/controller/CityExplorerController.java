package com.example.demo.cityexplorer.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.cityexplorer.dto.AttractionFilterRequest;
import com.example.demo.cityexplorer.dto.AttractionResponse;
import com.example.demo.cityexplorer.entity.CityDetail;
import com.example.demo.cityexplorer.enums.AttractionCategory;
import com.example.demo.cityexplorer.service.CityExplorerService;

@RestController
@RequestMapping("/api/city-explorer")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class CityExplorerController {

    private final CityExplorerService cityExplorerService;

    public CityExplorerController(CityExplorerService cityExplorerService) {
        this.cityExplorerService = cityExplorerService;
    }

    @GetMapping("/overview/{cityName}")
    public CityDetail getCityOverview(@PathVariable String cityName) {
        return cityExplorerService.getCityOverview(cityName);
    }

    @GetMapping("/attraction/{id}")
    public AttractionResponse getAttractionById(@PathVariable Long id) {
        return cityExplorerService.getAttractionById(id);
    }

    @GetMapping("/attractions")
    public List<AttractionResponse> getAttractionsByCity(@RequestParam String city) {
        return cityExplorerService.getAttractionsByCity(city);
    }

    @GetMapping("/attractions/category")
    public List<AttractionResponse> getAttractionsByCategory(
            @RequestParam String city,
            @RequestParam AttractionCategory category) {
        return cityExplorerService.getAttractionsByCategory(city, category);
    }

    @GetMapping("/attractions/top")
    public List<AttractionResponse> getTopRatedAttractions(@RequestParam String city) {
        return cityExplorerService.getTopRatedAttractions(city);
    }

  
    @GetMapping("/ai/{city}")
    public ResponseEntity<String> getAiRecommendations(
            @PathVariable String city, 
            @RequestParam(required = false) String query) {
        String aiResponse = cityExplorerService.getAiCityRecommendations(city, query);
        return ResponseEntity.ok(aiResponse);
    }

    @PostMapping("/attractions/filter")
    public Page<AttractionResponse> filterAttractions(
            @RequestBody AttractionFilterRequest filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "rating") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return cityExplorerService.filterAttractions(filter, page, size, sortBy, direction);
    }
}