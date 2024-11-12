package be.howest.adria.domain;

import java.time.LocalDateTime;

public class Order {
    private final Location location;
    private final Intensity intensity;
    private final int duration;
    private final LocalDateTime createdTime;

    public Order(Location location, Intensity intensity, int duration) {
        this.location = location;
        this.intensity = intensity;
        this.duration = duration;
        this.createdTime = LocalDateTime.now();
    }

    public Location getLocation() { return location; }
    public Intensity getIntensity() { return intensity; }
    public int getDuration() { return duration; }
    public LocalDateTime getCreatedTime() { return createdTime; }
}
