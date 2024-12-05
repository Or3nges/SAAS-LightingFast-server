package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class OrderTest {
    @Test
    void testOrderCreation() {
        Location location = new Location(51.0, 4.0);
        Intensity intensity = Intensity.HIGH;

        Order order = new Order(
                location,
                intensity,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                50,
                "user123"
        );

        assertNotNull(order.getOrderId());
        assertEquals(location, order.getLocation());
        assertEquals(intensity, order.getIntensity());
        assertEquals(50, order.getRange());
    }
}
