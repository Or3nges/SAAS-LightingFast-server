package be.howest.adria.domain;

public class SubscriptionDetails {
    private final String subscriptionType;
    private final String subscriptionPlan;
    private final int hours;
    private final int range;
    private final Intensity intensity;

    public SubscriptionDetails(String subscriptionType, String subscriptionPlan, int hours, int range, Intensity intensity) {
        this.subscriptionType = subscriptionType;
        this.subscriptionPlan = subscriptionPlan;
        this.hours = hours;
        this.range = range;
        this.intensity = intensity;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public String getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public int getHours() {
        return hours;
    }

    public int getRange() {
        return range;
    }

    public Intensity getIntensity() {
        return intensity;
    }
}