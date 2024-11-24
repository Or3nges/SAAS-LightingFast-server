package be.howest.adria.domain;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class Order {
    private String orderId;
    private Location location;
    private Intensity intensity;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int duration;

    public Order(Location location, Intensity intensity, LocalDateTime startTime, LocalDateTime endTime) {
        this.location = Objects.requireNonNull(location, "Location cannot be null");
        this.intensity = Objects.requireNonNull(intensity, "Intensity cannot be null");
        this.startTime = Objects.requireNonNull(startTime, "Start time cannot be null");
        this.endTime = Objects.requireNonNull(endTime, "End time cannot be null");
        this.duration = (int) Duration.between(startTime, endTime).getSeconds();
    }

    public Order(Location location, Intensity intensity, int duration) {
        this.location = Objects.requireNonNull(location, "Location cannot be null");
        this.intensity = Objects.requireNonNull(intensity, "Intensity cannot be null");
        this.startTime = LocalDateTime.now();
        this.endTime = this.startTime.plusSeconds(duration);
        this.duration = duration;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public static Order create(Location location, Intensity intensity, LocalDateTime startTime, LocalDateTime endTime) {
        return new Order(location, intensity, startTime, endTime);
    }

    public static Order createWithDuration(Location location, Intensity intensity, int duration) {
        return new Order(location, intensity, duration);
    }

    public String getOrderId() {
        return orderId;
    }

    public Location getLocation() {
        return location;
    }

    public Intensity getIntensity() {
        return intensity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public int getDuration() {
        return duration;
    }

    public long getDurationSeconds() {
        return Duration.between(startTime, endTime).getSeconds();
    }

    public boolean overlapsWith(Order other) {
        return this.location.equals(other.location) &&
                (this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime));
    }

    public void endOrder() {
        this.endTime = LocalDateTime.now();
        this.duration = (int) Duration.between(startTime, endTime).getSeconds();
    }
}