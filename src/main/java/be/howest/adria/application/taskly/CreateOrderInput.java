package be.howest.adria.application.taskly;

public class CreateOrderInput {
    private final double latitude;
    private final double longitude;
    private final String intensity;
    private final int duration;

    public CreateOrderInput(double latitude, double longitude, String intensity, int duration) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.intensity = intensity;
        this.duration = duration;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getIntensity() { return intensity; }
    public int getDuration() { return duration; }
}
