package com.project.mobility_data_platform.weather;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<WeatherObservation, Long> {
    Page<WeatherObservation> findByLocationNameIgnoreCase(String name, Pageable pageable);
}
