package com.example.demo.cityexplorer.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.demo.cityexplorer.dto.AttractionFilterRequest;
import com.example.demo.cityexplorer.dto.AttractionResponse;
import com.example.demo.cityexplorer.entity.Attraction;
import com.example.demo.cityexplorer.entity.CityDetail;
import com.example.demo.cityexplorer.enums.AttractionCategory;
import com.example.demo.cityexplorer.repository.AttractionRepository;
import com.example.demo.cityexplorer.repository.CityDetailRepository;
import com.example.demo.cityexplorer.service.CityExplorerService;

import jakarta.persistence.criteria.Predicate;

@Service
public class CityExplorerServiceImpl implements CityExplorerService {

    private final AttractionRepository attractionRepository;
    private final CityDetailRepository cityDetailRepository;
    private final RestClient restClient;
    private final String groqModel;

    public CityExplorerServiceImpl(
            AttractionRepository attractionRepository, 
            CityDetailRepository cityDetailRepository,
            @Value("${groq.api.key}") String apiKey,
            @Value("${groq.api.url}") String apiUrl,
            @Value("${groq.model}") String groqModel) {
        
        this.attractionRepository = attractionRepository;
        this.cityDetailRepository = cityDetailRepository;
        this.groqModel = groqModel;
        this.restClient = RestClient.builder()
                .baseUrl(apiUrl)
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    private AttractionResponse mapToResponse(Attraction item) {
        // ... (Keep your existing mapping logic unchanged)
        AttractionResponse res = new AttractionResponse();
        res.setId(item.getId());
        res.setName(item.getName());
        res.setCity(item.getCity());
        res.setArea(item.getArea());
        res.setCategory(item.getCategory());
        res.setDescription(item.getDescription());
        res.setBestTimeToVisit(item.getBestTimeToVisit());
        res.setEntryFee(item.getEntryFee());
        res.setExpenseTier(item.getExpenseTier());
        res.setRating(item.getRating());
        res.setTotalReviews(item.getTotalReviews());
        res.setOpeningHours(item.getOpeningHours());
        res.setAddress(item.getAddress());
        res.setLatitude(item.getLatitude());
        res.setLongitude(item.getLongitude());
        res.setMainImageUrl(item.getMainImageUrl());
        res.setGalleryImages(item.getGalleryImages());
        res.setHighlights(item.getHighlights());
        res.setVerified(item.getVerified());
        return res;
    }

    @Override
    public String getAiCityRecommendations(String city) {
        String systemPrompt = """
                You are an expert travel guide.

                Return ONLY valid JSON.

                Do not return markdown.
                Do not return explanations.
                Do not return code blocks.

                Return exactly this format:

                {
                  "city": "%s",
                  "places": [
                    {
                      "name": "",
                      "category": "",
                      "description": "",
                      "bestTimeToVisit": "",
                      "entryFee": "",
                      "openingHours": "",
                      "address": ""
                    }
                  ]
                }

                Return exactly 5 places.
                """.formatted(city);

        Map<String, Object> requestBody = Map.of(
            "model", groqModel,
            "temperature", 0.2,
            "messages", List.of(
                Map.of("role", "system", "content", systemPrompt),
                Map.of("role", "user", "content", "Explore " + city)
            ),
            "response_format", Map.of("type", "json_object")
        );

        try {
            Map<String, Object> response = restClient.post()
                    .body(requestBody)
                    .retrieve()
                    .body(Map.class);

            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            return (String) message.get("content");
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch AI recommendations from Groq", e);
        }
    }
    @Override
    public String getAiCityRecommendations(String city, String query) {
        // Use the user's custom query if provided, otherwise default to exploring the city
        String userContent = (query != null && !query.isBlank())
                ? query + " in " + city
                : "Explore " + city;

        String systemPrompt = """
                You are an expert travel guide.

                Return ONLY valid JSON.

                Do not return markdown.
                Do not return explanations.
                Do not return code blocks.

                Return exactly this format:

                {
                  "city": "%s",
                  "places": [
                    {
                      "name": "",
                      "category": "",
                      "description": "",
                      "bestTimeToVisit": "",
                      "entryFee": "",
                      "openingHours": "",
                      "address": ""
                    }
                  ]
                }

                Return relevant places matching the user's request.
                """.formatted(city);

        Map<String, Object> requestBody = Map.of(
            "model", groqModel,
            "temperature", 0.2,
            "messages", List.of(
                Map.of("role", "system", "content", systemPrompt),
                Map.of("role", "user", "content", userContent)
            ),
            "response_format", Map.of("type", "json_object")
        );

        try {
            Map<String, Object> response = restClient.post()
                    .body(requestBody)
                    .retrieve()
                    .body(Map.class);

            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            return (String) message.get("content");
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch AI recommendations from Groq", e);
        }
    }
    @Override
    public CityDetail getCityOverview(String city) {
        return cityDetailRepository.findByCityNameIgnoreCase(city)
                .orElseGet(() -> {
                    CityDetail defaultDetail = new CityDetail();
                    defaultDetail.setCityName(city);
                    defaultDetail.setDescription("Explore top attractions and AI recommendations for " + city + ".");
                    return defaultDetail;
                });
    }

    @Override
    public AttractionResponse getAttractionById(Long id) {
        Attraction attraction = attractionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attraction not found with id: " + id));
        return mapToResponse(attraction);
    }

    @Override
    public List<AttractionResponse> getAttractionsByCity(String city) {
        return attractionRepository.findByCityIgnoreCase(city).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttractionResponse> getAttractionsByCategory(String city, AttractionCategory category) {
        return attractionRepository.findByCityIgnoreCaseAndCategory(city, category).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttractionResponse> getTopRatedAttractions(String city) {
        return attractionRepository.findTop10ByCityIgnoreCaseOrderByRatingDesc(city).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<AttractionResponse> filterAttractions(AttractionFilterRequest filter, int page, int size, String sortBy, String direction) {
        Specification<Attraction> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getCity() != null && !filter.getCity().isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), filter.getCity().toLowerCase()));
            }
            if (filter.getCategory() != null) {
                predicates.add(cb.equal(root.get("category"), filter.getCategory()));
            }
            if (filter.getExpenseTier() != null) {
                predicates.add(cb.equal(root.get("expenseTier"), filter.getExpenseTier()));
            }
            if (filter.getMinRating() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("rating"), filter.getMinRating()));
            }
            if (filter.getVerifiedOnly() != null && filter.getVerifiedOnly()) {
                predicates.add(cb.equal(root.get("verified"), true));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return attractionRepository.findAll(spec, pageable).map(this::mapToResponse);
    }
}