package be.howest.adria.application.taskly;

import java.time.LocalDateTime;

public class CreateOrderInput {
    private final double latitude;
    private final double longitude;
    private final String intensity;
    private final LocalDateTime startingTime;
    private final LocalDateTime endTime;

    public CreateOrderInput(double latitude, double longitude, String intensity, LocalDateTime startingTime, LocalDateTime endTime) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.intensity = intensity;
        this.startingTime = startingTime;
        this.endTime = endTime;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getIntensity() {
        return intensity;
    }

    public LocalDateTime getStartingTime() {
        return startingTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}