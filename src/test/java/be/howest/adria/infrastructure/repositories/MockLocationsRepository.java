package be.howest.adria.infrastructure.repositories;

import be.howest.adria.application.contracts.repositories.LocationsRepository;
import be.howest.adria.domain.LocationWithEndTime;

import java.util.ArrayDeque;
import java.util.Deque;

public class MockLocationsRepository implements LocationsRepository {
    private final Deque<LocationWithEndTime> locations = new ArrayDeque<>();

    @Override
    public Deque<LocationWithEndTime> getAllLocations() {
        return new ArrayDeque<>(locations);
    }

    public void addLocation(LocationWithEndTime location) {
        locations.add(location);
    }
}