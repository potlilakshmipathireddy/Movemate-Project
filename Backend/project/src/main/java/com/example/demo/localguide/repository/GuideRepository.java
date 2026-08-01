package com.example.demo.localguide.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.demo.localguide.entity.Guide;

@Repository
public interface GuideRepository extends JpaRepository<Guide, Long>, JpaSpecificationExecutor<Guide> {

    List<Guide> findByCityIgnoreCase(String city);

    List<Guide> findByCityIgnoreCaseAndRatingGreaterThanEqual(String city, Double rating);

    List<Guide> findTop10ByIsAvailableTrueOrderByRatingDesc();
    
}