package be.howest.adria.domain;

import java.time.Duration;
import java.time.LocalDateTime;

public class Order {
    private String orderId;
    private Location location;
    private Intensity intensity;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int duration;

    // Updated constructor to include duration as an optional parameter
    public Order(Location location, Intensity intensity, LocalDateTime startTime, LocalDateTime endTime) {
        this.location = location;
        this.intensity = intensity;
        this.startTime = startTime;
        this.endTime = endTime;
        this.duration = (int) Duration.between(startTime, endTime).getSeconds();
    }

    public Order(Location location, Intensity intensity, int duration) {
        this.location = location;
        this.intensity = intensity;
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
