package com.project.mobility_data_platform.location;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

class LocationServiceTest {

    @Test
    void createSavesLocation() {
        LocationRepository repo = mock(LocationRepository.class);
        when(repo.save(any(Location.class))).thenAnswer(i -> i.getArgument(0));

        Location result = new LocationService(repo)
                .create(new LocationRequest("Pune", 18.52, 73.85));

        assertEquals("Pune", result.getName());
        verify(repo).save(any(Location.class));
    }
}