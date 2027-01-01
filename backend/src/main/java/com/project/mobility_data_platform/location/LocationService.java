package com.project.mobility_data_platform.location;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LocationService {
    private final LocationRepository repo;

    public LocationService(LocationRepository repo) { this.repo = repo; }

    public List<Location> findAll() { return repo.findAll(); }

    public Location create(LocationRequest r) {
        return repo.save(new Location(r.name(), r.latitude(), r.longitude()));
    }
}