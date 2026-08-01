package com.example.demo.savedplaces.service;

import java.util.List;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.savedplaces.entity.SavedPlace;
import com.example.demo.savedplaces.repository.SavedPlaceRepository;

@Service
public class SavedPlaceService {

    private final SavedPlaceRepository repository;

    public SavedPlaceService(SavedPlaceRepository repository) {
        this.repository = repository;
    }

    private String getCurrentUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    public SavedPlace savePlace(SavedPlace place) {
        String userEmail = getCurrentUserEmail();
        if (repository.existsByUserEmailAndTargetIdAndCategory(userEmail, place.getTargetId(), place.getCategory())) {
            throw new RuntimeException("Already saved!");
        }
        place.setUserEmail(userEmail);
        return repository.save(place);
    }

    public List<SavedPlace> getMySavedPlaces() {
        return repository.findByUserEmailOrderBySavedAtDesc(getCurrentUserEmail());
    }

    @Transactional
    public void removeSavedPlace(Long id) {
        repository.deleteById(id);
    }
}