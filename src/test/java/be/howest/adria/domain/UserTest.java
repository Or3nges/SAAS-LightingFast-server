package be.howest.adria.domain;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void testUserCreationWithoutSubscription() {
        User user = User.create();
        assertNotNull(user.getId());
        assertNull(user.getSubscription());
        assertEquals(0, user.getOrders().size());
    }

    @Test
    void testUserCreationWithSubscription() {
        Subscription subscription = new Subscription(1);
        User user = User.create(subscription);
        assertNotNull(user.getId());
        assertEquals(subscription, user.getSubscription());
    }
    @Test
    void testSetSubscription() {
        User user = User.create();
        Subscription subscription = new Subscription(2);
        user.setSubscription(subscription);
        assertEquals(subscription, user.getSubscription());
    }
    @Test
    void testRemainingAllowedTime() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, "High", null, null, null, null);
        User user = User.create(subscription);
        assertEquals(36000, user.getRemainingAllowedTimeInSeconds());
    }
}
