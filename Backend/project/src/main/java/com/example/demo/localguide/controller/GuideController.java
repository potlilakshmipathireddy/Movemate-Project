package com.example.demo.localguide.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.localguide.dto.GuideFilterRequest;
import com.example.demo.localguide.dto.GuideRequest;
import com.example.demo.localguide.dto.GuideResponse;
import com.example.demo.localguide.service.GuideService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class GuideController {

    private final GuideService guideService;

    public GuideController(GuideService guideService) {
        this.guideService = guideService;
    }
   
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public GuideResponse addGuide(@Valid @RequestBody GuideRequest request) {
        return guideService.addGuide(request);
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteGuide(@PathVariable Long id) {
        guideService.deleteGuide(id);
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public GuideResponse updateGuide(@PathVariable Long id, @Valid @RequestBody GuideRequest request) {
        return guideService.updateGuide(id, request);
    }
    
    @GetMapping("/{id}")
    public GuideResponse getGuideById(@PathVariable Long id) {
        return guideService.getGuideById(id);
    }

    @GetMapping("/search")
    public List<GuideResponse> searchGuidesByCity(@RequestParam String city) {
        return guideService.searchGuidesByCity(city);
    }

    @GetMapping("/ai-recommendations")
    public List<GuideResponse> getAIRecommendedGuides(
            @RequestParam String city,
            @RequestParam(required = false) String preferredLanguage,
            @RequestParam(required = false) Double maxBudget) {
        return guideService.getAIRecommendedGuides(city, preferredLanguage, maxBudget);
    }

    @PostMapping("/filter")
    public Page<GuideResponse> filterGuides(
            @RequestBody GuideFilterRequest filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "rating") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return guideService.filterGuides(filter, page, size, sortBy, direction);
    }
    @GetMapping
    public List<GuideResponse> getAllGuides() {
        return guideService.getAllGuides(); 
    }
}