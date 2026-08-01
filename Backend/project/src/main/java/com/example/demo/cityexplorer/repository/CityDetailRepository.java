package com.example.demo.cityexplorer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.cityexplorer.entity.CityDetail;

@Repository
public interface CityDetailRepository extends JpaRepository<CityDetail, Long> {

    Optional<CityDetail> findByCityNameIgnoreCase(String cityName);
}