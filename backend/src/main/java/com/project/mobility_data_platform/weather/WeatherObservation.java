package com.project.mobility_data_platform.weather;

import java.time.LocalDateTime;

import com.project.mobility_data_platform.location.Location;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "weather_observations",
       uniqueConstraints = @UniqueConstraint(columnNames = {"location_id", "observed_at"}))
public class WeatherObservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;

    @Column(name = "observed_at", nullable = false)
    private LocalDateTime observedAt;

    @Column(name = "temperature_c")
    private Double temperatureC;

    private Double precipitationMm;
    private Double windSpeedKmh;

    public LocalDateTime getObservedAt() { return observedAt; }
    public Double getTemperatureC() { return temperatureC; }
    public Double getPrecipitationMm() { return precipitationMm; }
    public Double getWindSpeedKmh() { return windSpeedKmh; }
}