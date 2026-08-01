package com.example.demo.localguide.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.localguide.dto.GuideFilterRequest;
import com.example.demo.localguide.dto.GuideRequest;
import com.example.demo.localguide.dto.GuideResponse;
import com.example.demo.localguide.entity.Guide;
import com.example.demo.localguide.enums.Gender;
import com.example.demo.localguide.enums.GuideType;
import com.example.demo.localguide.repository.GuideRepository;
import com.example.demo.localguide.service.GuideService;

import jakarta.persistence.criteria.Predicate;

@Service
public class GuideServiceImpl implements GuideService {

    private final GuideRepository guideRepository;

    public GuideServiceImpl(GuideRepository guideRepository) {
        this.guideRepository = guideRepository;
    }

    private GuideResponse mapToResponse(Guide guide) {
        GuideResponse res = new GuideResponse();
        res.setId(guide.getId());
        res.setName(guide.getName());
        res.setAge(guide.getAge());
        res.setGender(guide.getGender());
        res.setVerified(guide.getVerified());
        res.setCity(guide.getCity());
        res.setSpecialization(guide.getSpecialization());
        res.setExperienceYears(guide.getExperienceYears());
        res.setHourlyRate(guide.getHourlyRate());
        res.setRating(guide.getRating());
        res.setTotalReviews(guide.getTotalReviews());
        res.setGuideType(guide.getGuideType());
        res.setIsAvailable(guide.getIsAvailable());
        res.setLanguages(guide.getLanguages());
        res.setServicesOffered(guide.getServicesOffered());
        res.setAbout(guide.getAbout());
        res.setProfileImageUrl(guide.getProfileImageUrl());
        return res;
    }

    @Override
    public GuideResponse getGuideById(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found with id: " + id));
        return mapToResponse(guide);
    }

    @Override
    public List<GuideResponse> searchGuidesByCity(String city) {
        return guideRepository.findByCityIgnoreCase(city).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<GuideResponse> getAIRecommendedGuides(String city, String preferredLanguage, Double maxBudget) {
        List<Guide> guides = guideRepository.findByCityIgnoreCase(city);

        return guides.stream()
                .filter(g -> maxBudget == null || g.getHourlyRate() <= maxBudget)
                .sorted((g1, g2) -> {
                    boolean lang1Match = preferredLanguage != null && g1.getLanguages() != null && g1.getLanguages().stream()
                            .anyMatch(l -> l.equalsIgnoreCase(preferredLanguage));
                    boolean lang2Match = preferredLanguage != null && g2.getLanguages() != null && g2.getLanguages().stream()
                            .anyMatch(l -> l.equalsIgnoreCase(preferredLanguage));

                    if (lang1Match != lang2Match) {
                        return lang1Match ? -1 : 1;
                    }
                    return Double.compare(g2.getRating(), g1.getRating());
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<GuideResponse> filterGuides(GuideFilterRequest filter, int page, int size, String sortBy, String direction) {
        Specification<Guide> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getCity() != null && !filter.getCity().isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), filter.getCity().toLowerCase()));
            }
            if (filter.getMinExperience() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("experienceYears"), filter.getMinExperience()));
            }
            if (filter.getGender() != null) {
                predicates.add(cb.equal(root.get("gender"), filter.getGender()));
            }
            if (filter.getGuideType() != null) {
                predicates.add(cb.equal(root.get("guideType"), filter.getGuideType()));
            }
            if (filter.getMaxHourlyRate() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("hourlyRate"), filter.getMaxHourlyRate()));
            }
            if (filter.getMinRating() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("rating"), filter.getMinRating()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return guideRepository.findAll(spec, pageable).map(this::mapToResponse);
    }

    @Override
    public GuideResponse addGuide(GuideRequest request) {
        Guide guide = new Guide();
        guide.setName(request.getName());
        guide.setCity(request.getCity());
        guide.setAbout(request.getAbout());
        
        
        if (request.getGuideType() != null) {
            guide.setGuideType(GuideType.valueOf(request.getGuideType())); 
        }
        if (request.getGender() != null) {
            guide.setGender(Gender.valueOf(request.getGender())); 
        }
        
        guide.setHourlyRate(request.getHourlyRate());
        guide.setExperienceYears(request.getExperienceYears());
        guide.setAge(request.getAge());
        guide.setSpecialization(request.getSpecialization());
        guide.setProfileImageUrl(request.getProfileImageUrl());
        guide.setIsAvailable(request.getIsAvailable());
        guide.setVerified(request.getVerified());
        
        // If languages/services are sent as strings or lists
        guide.setLanguages(request.getLanguages());
        guide.setServicesOffered(request.getServicesOffered());
        
        Guide savedGuide = guideRepository.save(guide);
        return mapToResponse(savedGuide);
    }

    @Override
    public void deleteGuide(Long id) {
        if (!guideRepository.existsById(id)) {
            throw new RuntimeException("Guide not found with id: " + id);
        }
        guideRepository.deleteById(id);
    }
    @Override
    public GuideResponse updateGuide(Long id, GuideRequest request) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found with id: " + id));

        guide.setName(request.getName());
        guide.setCity(request.getCity());
        guide.setAbout(request.getAbout());
        
        if (request.getGuideType() != null && !request.getGuideType().isBlank()) {
            guide.setGuideType(GuideType.valueOf(request.getGuideType())); 
        }
        if (request.getGender() != null && !request.getGender().isBlank()) {
            guide.setGender(Gender.valueOf(request.getGender())); 
        }
        
        guide.setHourlyRate(request.getHourlyRate());
        guide.setExperienceYears(request.getExperienceYears());
        guide.setAge(request.getAge());
        guide.setSpecialization(request.getSpecialization());
        guide.setProfileImageUrl(request.getProfileImageUrl());
        guide.setIsAvailable(request.getIsAvailable());
        guide.setVerified(request.getVerified());
        guide.setLanguages(request.getLanguages());
        guide.setServicesOffered(request.getServicesOffered());

        Guide updatedGuide = guideRepository.save(guide);
        return mapToResponse(updatedGuide);
    }
   @Override
   public List<GuideResponse> getAllGuides() {
       return guideRepository.findAll().stream()
               .map(this::mapToResponse)
               .collect(Collectors.toList());
   }
}