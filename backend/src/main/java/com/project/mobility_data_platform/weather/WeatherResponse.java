package com.project.mobility_data_platform.weather;

import java.time.LocalDateTime;

public record WeatherResponse(LocalDateTime observedAt, Double temperatureC,
        Double precipitationMm, Double windSpeedKmh) {}