package com.example.demo.savedplaces.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.demo.savedplaces.entity.SavedPlace;
import com.example.demo.savedplaces.service.SavedPlaceService;

@RestController
@RequestMapping("/api/saved-places")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class SavedPlaceController {

    private final SavedPlaceService service;

    public SavedPlaceController(SavedPlaceService service) {
        this.service = service;
    }

    @PostMapping
    public SavedPlace savePlace(@RequestBody SavedPlace place) {
        return service.savePlace(place);
    }

    @GetMapping
    public List<SavedPlace> getMySavedPlaces() {
        return service.getMySavedPlaces();
    }

    @DeleteMapping("/{id}")
    public String removeSavedPlace(@PathVariable Long id) {
        service.removeSavedPlace(id);
        return "Place removed successfully";
    }
}