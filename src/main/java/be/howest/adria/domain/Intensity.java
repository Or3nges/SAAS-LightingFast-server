package be.howest.adria.domain;

public enum Intensity {
    LOW(40), MEDIUM(60), HIGH(80), ULTRA_HIGH(100);

    private final int percentage;

    Intensity(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() {
        return percentage;
    }

    public static Intensity fromString(String intensity) {
        try {
            return Intensity.valueOf(intensity.toUpperCase());
        } catch (IllegalArgumentException e) {
            return LOW;
        }
    }

    public static boolean isValidIntensity(int intensity) {
        return intensity >= 1 && intensity <= 100;
    }

    public static int parseIntensity(String intensity) {
        if (intensity.endsWith("%")) {
            return Integer.parseInt(intensity.substring(0, intensity.length() - 1));
        } else {
            return Integer.parseInt(intensity);
        }
    }
}