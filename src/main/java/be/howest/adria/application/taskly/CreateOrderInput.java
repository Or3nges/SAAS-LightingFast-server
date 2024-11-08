package be.howest.adria.application.taskly;

import java.time.LocalDateTime;

public class CreateOrderInput {

    private final String userId;
    private final double latitude;
    private final double longitude;
    private final String intensity;
    private final LocalDateTime startingTime;
    private final LocalDateTime endTime;  // Added endTime field

    public CreateOrderInput(String userId, double latitude, double longitude, String intensity, LocalDateTime startingTime, LocalDateTime endTime) {
        this.userId = userId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.intensity = intensity;
        this.startingTime = startingTime;
        this.endTime = endTime;  // Initialize endTime
    }

    public String getUserId() {
        return userId;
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