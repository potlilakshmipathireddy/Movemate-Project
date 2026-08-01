package com.example.demo.RoomMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.demo.RoomMate.dto.RoomMateRequest;
import com.example.demo.RoomMate.dto.RoomMateResponse;
import com.example.demo.RoomMate.enums.FoodPreference;
import com.example.demo.RoomMate.enums.Gender;
import com.example.demo.RoomMate.enums.Occupation;
import com.example.demo.RoomMate.service.RoomMateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/roommate")
@CrossOrigin(origins = "*")
@Validated
public class RoomMateController {

    private final RoomMateService roomMateService;

    @Autowired
    public RoomMateController(RoomMateService roomMateService) {
        this.roomMateService = roomMateService;
    }

    // Add Roommate Profile
    @PostMapping("/add")
    public RoomMateResponse addRoommate(@Valid @RequestBody RoomMateRequest request) {
        return roomMateService.addRoommate(request);
    }

    // Update Roommate Profile
    @PutMapping("/update/{id}")
    public RoomMateResponse updateRoommate(
            @PathVariable Long id,
            @Valid @RequestBody RoomMateRequest request) {

        return roomMateService.updateRoommate(id, request);
    }

    // Delete Roommate Profile
    @DeleteMapping("/delete/{id}")
    public String deleteRoommate(@PathVariable Long id) {

        roomMateService.deleteRoommate(id);

        return "Roommate deleted successfully.";
    }

    // Get Roommate By Id
    @GetMapping("/{id}")
    public RoomMateResponse getRoommateById(@PathVariable Long id) {

        return roomMateService.getRoommateById(id);
    }

    // Get Logged In User Roommate Profiles
    @GetMapping("/my")
    public List<RoomMateResponse> getMyRoommates() {

        return roomMateService.getMyRoommates();
    }

    // Get All Roommates (Pagination)
    @GetMapping("/all")
    public Page<RoomMateResponse> getAllRoommates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return roomMateService.getAllRoommates(page, size);
    }

    // Search By City
    @GetMapping("/search/city")
    public List<RoomMateResponse> searchByCity(
            @RequestParam String city) {

        return roomMateService.searchByCity(city);
    }

    // Search By Area
    @GetMapping("/search/area")
    public List<RoomMateResponse> searchByArea(
            @RequestParam String area) {

        return roomMateService.searchByArea(area);
    }

    // Search By Gender
    @GetMapping("/search/gender")
    public List<RoomMateResponse> searchByGender(
            @RequestParam Gender gender) {

        return roomMateService.searchByGender(gender);
    }

    // Search By Occupation
    @GetMapping("/search/occupation")
    public List<RoomMateResponse> searchByOccupation(
            @RequestParam Occupation occupation) {

        return roomMateService.searchByOccupation(occupation);
    }

    // Search By Food Preference
    @GetMapping("/search/food")
    public List<RoomMateResponse> searchByFoodPreference(
            @RequestParam FoodPreference foodPreference) {

        return roomMateService.searchByFoodPreference(foodPreference);
    }

    // Search By Budget Range
    @GetMapping("/search/budget")
    public List<RoomMateResponse> searchByBudget(
            @RequestParam Double min,
            @RequestParam Double max) {

        return roomMateService.searchByBudgetBetween(min, max);
    }

    // Search Budget Less Than
    @GetMapping("/search/budget/less")
    public List<RoomMateResponse> searchBudgetLessThan(
            @RequestParam Double budget) {

        return roomMateService.searchByBudgetLessThan(budget);
    }

    // Search Budget Greater Than
    @GetMapping("/search/budget/greater")
    public List<RoomMateResponse> searchBudgetGreaterThan(
            @RequestParam Double budget) {

        return roomMateService.SearchByBudgetGreaterThan(budget);
    }

    // Latest Roommate Profiles
    @GetMapping("/latest")
    public List<RoomMateResponse> latestRoommates() {

        return roomMateService.searchTop10ByOrderByCreatedAtDesc();
    }

    // Total Roommate Profiles
    @GetMapping("/count")
    public long totalRoommates() {

        return roomMateService.totalRoommates();
    }

    // Delete All Logged In User Roommate Profiles
    @DeleteMapping("/delete/my")
    public String deleteAllMyRoommates() {

        roomMateService.deleteAllMyRoommates();

        return "All your roommate profiles deleted successfully.";
    }

    // Check Roommate Exists
    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {

        return roomMateService.exists(id);
    }

}