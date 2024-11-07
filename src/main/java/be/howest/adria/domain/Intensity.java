package be.howest.adria.domain;

public enum Intensity {
    LOW(40),
    MEDIUM(60),
    HIGH(80),
    ULTRA_HIGH(100);

    private final int percentage;

    Intensity(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() {
        return percentage;
    }
}


