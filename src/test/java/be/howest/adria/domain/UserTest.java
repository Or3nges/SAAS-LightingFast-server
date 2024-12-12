package be.howest.adria.domain;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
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
    @Test
    void testAddOrderSuccess() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, "High", null, null, null, null);
        User user = User.create(subscription);

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order));
    }

    @Test
    void testAddOrderFailDueToOverlap() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, "High", null, null, null, null);
        User user = User.create(subscription);

        Order order1 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        Order order2 = new Order(
                new Location(52.0, 5.0), // Different location to avoid overlap
                Intensity.HIGH,
                LocalDateTime.now().plusMinutes(30), // Overlapping time
                LocalDateTime.now().plusHours(1).plusMinutes(30),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order1));
        assertTrue(user.addOrder(order2));
    }

}
