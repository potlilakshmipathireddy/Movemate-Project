package com.example.demo.savedplaces.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.savedplaces.entity.SavedPlace;

@Repository
public interface SavedPlaceRepository extends JpaRepository<SavedPlace, Long> {

    List<SavedPlace> findByUserEmailOrderBySavedAtDesc(String userEmail);

    boolean existsByUserEmailAndTargetIdAndCategory(String userEmail, Long targetId, String category);

    void deleteByUserEmailAndTargetIdAndCategory(String userEmail, Long targetId, String category);
}