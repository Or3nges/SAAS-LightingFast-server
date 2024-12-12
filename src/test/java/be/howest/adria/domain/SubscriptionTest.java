package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubscriptionTest {
    @Test
    void testSubscriptionCreation() {
        Subscription subscription = new Subscription(
                1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info",
                "Request Info", "Support", BigDecimal.valueOf(19.99)
        );

        assertEquals(1, subscription.getSubscriptionId());
        assertEquals("Basic", subscription.getSubscriptionType());
        assertEquals(10, subscription.getHours());
    }

    @Test
    void testSetSubscriptionId() {
        Subscription subscription = new Subscription(1);
        subscription.setSubscriptionId(2);
        assertEquals(2, subscription.getSubscriptionId());
    }

    @Test
    void testGetSubscriptionPlan() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals("Monthly", subscription.getSubscriptionPlan());
    }

    @Test
    void testGetRange() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals(100, subscription.getRange());
    }

    @Test
    void testGetIntensity() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals(Intensity.getIntensityLevel("High"), subscription.getIntensity());
    }

    @Test
    void testGetExtraInformation() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals("Extra Info", subscription.getExtraInformation());
    }

    @Test
    void testGetRequestInformation() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals("Request Info", subscription.getRequestInformation());
    }

    @Test
    void testGetSubscriptionSupport() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals("Support", subscription.getSubscriptionSupport());
    }

    @Test
    void testGetPrice() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(19.99));
        assertEquals(BigDecimal.valueOf(19.99), subscription.getPrice());
    }
}