package be.howest.adria.application.taskly;

import java.time.LocalDateTime;
import java.util.UUID;

public class CreateOrderInput {
    private UUID userId;
    private double latitude;
    private double longitude;
    private int intensity;
    private LocalDateTime startingTime;
    private int range;
    private int duration;

    public CreateOrderInput(UUID userId, double latitude, double longitude, int intensity, LocalDateTime startingTime, int range, int duration) {
        this.userId = userId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.intensity = intensity;
        this.startingTime = startingTime;
        this.range = range;
        this.duration = duration;
    }

    public UUID getUserId() {
        return userId;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public int getIntensity() {
        return intensity;
    }

    public LocalDateTime getStartingTime() {
        return startingTime;
    }

    public int getRange() {
        return range;
    }

    public int getDuration() {
        return duration;
    }
}