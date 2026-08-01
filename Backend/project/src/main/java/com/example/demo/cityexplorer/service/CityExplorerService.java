package com.example.demo.cityexplorer.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.cityexplorer.dto.AttractionFilterRequest;
import com.example.demo.cityexplorer.dto.AttractionResponse;
import com.example.demo.cityexplorer.entity.CityDetail;
import com.example.demo.cityexplorer.enums.AttractionCategory;

public interface CityExplorerService {

    CityDetail getCityOverview(String city);

    AttractionResponse getAttractionById(Long id);

    List<AttractionResponse> getAttractionsByCity(String city);

    List<AttractionResponse> getAttractionsByCategory(String city, AttractionCategory category);

    List<AttractionResponse> getTopRatedAttractions(String city);

    Page<AttractionResponse> filterAttractions(AttractionFilterRequest filter, int page, int size, String sortBy, String direction);
    String getAiCityRecommendations(String city);
    String getAiCityRecommendations(String city, String query);
    
}