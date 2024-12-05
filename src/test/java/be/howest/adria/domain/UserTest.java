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
}
