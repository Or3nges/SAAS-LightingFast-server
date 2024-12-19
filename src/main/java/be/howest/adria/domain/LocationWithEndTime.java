package be.howest.adria.domain;

import java.time.LocalDateTime;

public class LocationWithEndTime extends Location {
    private final LocalDateTime endTime;

    public LocationWithEndTime(double latitude, double longitude, LocalDateTime endTime) {
        super(latitude, longitude);
        this.endTime = endTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}