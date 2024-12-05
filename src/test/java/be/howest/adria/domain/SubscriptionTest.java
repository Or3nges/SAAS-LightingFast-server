package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubscriptionTest {
    @Test
    void testSubscriptionCreation() {
        Subscription subscription = new Subscription(
                1, "Basic", "Monthly", 10, 100, "High", "Extra Info",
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
}
