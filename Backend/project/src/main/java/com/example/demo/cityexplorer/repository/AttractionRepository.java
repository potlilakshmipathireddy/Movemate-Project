package com.example.demo.cityexplorer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.demo.cityexplorer.entity.Attraction;
import com.example.demo.cityexplorer.enums.AttractionCategory;

@Repository
public interface AttractionRepository extends JpaRepository<Attraction, Long>, JpaSpecificationExecutor<Attraction> {

    List<Attraction> findByCityIgnoreCase(String city);

    List<Attraction> findByCityIgnoreCaseAndCategory(String city, AttractionCategory category);

    List<Attraction> findTop10ByCityIgnoreCaseOrderByRatingDesc(String city);
}