package be.howest.adria.application.taskly;

import be.howest.adria.domain.LocationWithEndTime;

import java.util.Deque;

public class GetAllLocationsOutput {

    private final Deque<LocationWithEndTime> locations;

    public GetAllLocationsOutput(Deque<LocationWithEndTime> locations) {
        this.locations = locations;
    }

    public Deque<LocationWithEndTime> getLocations() {
        return locations;
    }
}