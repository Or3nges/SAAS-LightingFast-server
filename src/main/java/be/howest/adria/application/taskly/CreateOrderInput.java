package be.howest.adria.application.taskly;

import java.time.LocalDateTime;
import java.util.UUID;

public class CreateOrderInput {
    private final double latitude;
    private final double longitude;
    private final int range;
    private final int intensity;
    private final UUID userId;
    private final LocalDateTime startingTime;
    private final LocalDateTime endTime;

    public CreateOrderInput(double latitude, double longitude, int range, int intensity, UUID userId, LocalDateTime startingTime, LocalDateTime endTime) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.range = range;
        this.intensity = intensity;
        this.userId = userId;
        this.startingTime = startingTime;
        this.endTime = endTime;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public int getRange() {
        return range;
    }

    public int getIntensity() {
        return intensity;
    }

    public UUID getUserId() {
        return userId;
    }

    public LocalDateTime getStartingTime() {
        return startingTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}