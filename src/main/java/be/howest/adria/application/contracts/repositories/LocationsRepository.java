package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.LocationWithEndTime;

import java.util.Deque;

public interface LocationsRepository {
    Deque<LocationWithEndTime> getAllLocations();
}