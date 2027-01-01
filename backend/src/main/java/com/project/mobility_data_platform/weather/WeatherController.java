package com.project.mobility_data_platform.weather;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/weather")
public class WeatherController {
    private final WeatherRepository repo;

    public WeatherController(WeatherRepository repo) { this.repo = repo; }

    @GetMapping
    public PagedModel<WeatherResponse> find(
            @RequestParam("city") String city,
            @PageableDefault(size = 20, sort = "observedAt") Pageable pageable) {
        return new PagedModel<>(repo.findByLocationNameIgnoreCase(city, pageable)
                .map(w -> new WeatherResponse(w.getObservedAt(), w.getTemperatureC(),
                        w.getPrecipitationMm(), w.getWindSpeedKmh())));
    }
}