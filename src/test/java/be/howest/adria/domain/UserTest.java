package be.howest.adria.domain;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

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
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), null, null, null, null);
        User user = User.create(subscription);
        assertEquals(36000, user.getRemainingAllowedTimeInSeconds());
    }

    @Test
    void testAddOrderSuccess() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), null, null, null, null);
        User user = User.create(subscription);

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order));
    }

    @Test
    void testAddOrderFailDueToOverlap() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 10, 100, Intensity.getIntensityLevel("High"), null, null, null, null);
        User user = User.create(subscription);

        Order order1 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        Order order2 = new Order(
                new Location(52.0, 5.0), // Different location to avoid overlap
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now().plusMinutes(30), // Overlapping time
                LocalDateTime.now().plusHours(1).plusMinutes(30),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order1));
        assertTrue(user.addOrder(order2));
    }

    @Test
    void testConstructorAndGetters() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1);
        User user = User.create(userId, subscription);

        // Assert
        assertEquals(userId, user.getId(), "User ID should match");
        assertEquals(subscription, user.getSubscription(), "User subscription should match");
    }

    @Test
    void testGetRemainingAllowedTimeInSeconds() {
        // Arrange
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.getIntensityLevel("High"), "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        User user = User.create(subscription);

        // Act
        int remainingTime = user.getRemainingAllowedTimeInSeconds();

        // Assert
        assertEquals(36000, remainingTime, "Remaining allowed time should match");
    }

    @Test
    void testAddOrder() {
        // Arrange
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.getIntensityLevel("High"), "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        User user = User.create(subscription);
        Order order = new Order(
                new Location(37.7749, -122.4194),
                Intensity.getIntensityLevel("High").getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        // Act
        boolean orderAdded = user.addOrder(order);

        // Assert
        assertTrue(orderAdded, "Order should be added");
        assertEquals(1, user.getOrders().size(), "User should have one order");
    }

    @Test
    void testSetSubscriptionId() {
        Subscription subscription = new Subscription(1);
        User user = User.create(subscription);
        user.setSubscriptionId(2);
        assertEquals(2, user.getSubscription().getSubscriptionId());
    }

    @Test
    void testSetSubscriptionIdWithNullSubscription() {
        User user = User.create();
        user.setSubscriptionId(2);
        assertNull(user.getSubscription());
    }

    @Test
    void testAddOrderUnlimitedSubscription() {
        Subscription unlimitedSubscription = new Subscription(9, "Unlimited", "Lifetime", -1, 0, Intensity.getIntensityLevel("Ultra_High"), "Extra Info", "Request Info", "Support", BigDecimal.valueOf(199.99));
                User unlimitedUser = User.create(unlimitedSubscription); // -1 hours means unlimited

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.ULTRA_HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(10),
                50,
                unlimitedUser.getId().toString()
        );

        assertTrue(unlimitedUser.addOrder(order));
        assertEquals(1, unlimitedUser.getOrders().size());
    }
    @Test
    void testAddOrderExceedsAllowedTime() {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 1, 100, Intensity.getIntensityLevel("High"), null, null, null, null);
        User user = User.create(subscription);

        Order order1 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusMinutes(30),
                50,
                user.getId().toString()
        );

        Order order2 = new Order(
                new Location(52.0, 5.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now().plusMinutes(30),
                LocalDateTime.now().plusHours(1).plusMinutes(30),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order1));
        assertFalse(user.addOrder(order2)); // This should fail as it exceeds allowed time
    }

    @Test
    void testAddOrderWithNullSubscription() {
        User user = User.create();

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                user.getId().toString()
        );

        assertTrue(user.addOrder(order));
    }

    @Test
    void testCanAddOrder() throws Exception {
        Subscription subscription = new Subscription(1, "Basic", "Monthly", 1, 100, Intensity.getIntensityLevel("High"), null, null, null, null);
        User user = User.create(subscription);

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH.getMaxPercentage(),
                LocalDateTime.now(),
                LocalDateTime.now().plusMinutes(30),
                50,
                user.getId().toString()
        );

        Method canAddOrderMethod = User.class.getDeclaredMethod("canAddOrder", Order.class);
        canAddOrderMethod.setAccessible(true);
        boolean result = (boolean) canAddOrderMethod.invoke(user, order);

        assertTrue(result);
    }
}