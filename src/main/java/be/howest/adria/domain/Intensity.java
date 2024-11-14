package be.howest.adria.domain;

public enum Intensity {
    LOW, MEDIUM, HIGH, ULTRA_HIGH;

    public static Intensity fromString(String intensity) {
        try {
            return Intensity.valueOf(intensity.toUpperCase());
        } catch (IllegalArgumentException e) {
            return LOW; // Default value if input is invalid
        }
    }
}
