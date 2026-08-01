package com.example.demo.localguide.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.localguide.dto.GuideFilterRequest;
import com.example.demo.localguide.dto.GuideRequest;
import com.example.demo.localguide.dto.GuideResponse;

import jakarta.validation.Valid;

public interface GuideService {

    GuideResponse getGuideById(Long id);
   GuideResponse addGuide(GuideRequest request);

    List<GuideResponse> searchGuidesByCity(String city);

    List<GuideResponse> getAIRecommendedGuides(String city, String preferredLanguage, Double maxBudget);

    Page<GuideResponse> filterGuides(GuideFilterRequest filter, int page, int size, String sortBy, String direction);
	void deleteGuide(Long id);
	GuideResponse updateGuide(Long id, GuideRequest request);
	List<GuideResponse> getAllGuides();
}