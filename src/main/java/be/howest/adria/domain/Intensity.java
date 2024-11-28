package be.howest.adria.domain;

public enum Intensity {
    LOW(40), MEDIUM(60), HIGH(80), ULTRA_HIGH(100);

    private final int maxPercentage;

    Intensity(int maxPercentage) {
        this.maxPercentage = maxPercentage;
    }

    public int getMaxPercentage() {
        return maxPercentage;
    }

    public static boolean isValidIntensity(int intensity) {
        return intensity >= 1 && intensity <= 100;
    }

    public static Intensity getIntensityLevel(int intensity) {
        if (intensity <= LOW.getMaxPercentage()) {
            return LOW;
        } else if (intensity <= MEDIUM.getMaxPercentage()) {
            return MEDIUM;
        } else if (intensity <= HIGH.getMaxPercentage()) {
            return HIGH;
        } else {
            return ULTRA_HIGH;
        }
    }

    public static boolean isWithinMaxIntensity(int intensity, Intensity level) {
        return intensity <= level.getMaxPercentage();
    }
}