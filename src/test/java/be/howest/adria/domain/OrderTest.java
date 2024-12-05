package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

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
    @Test
    void testOrderDuration() {
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = startTime.plusHours(1);

        Order order = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                startTime,
                endTime,
                50,
                "yaya19"
        );

        assertEquals(3600, order.getDurationSeconds());
    }
    @Test
    void testOrderOverlap() {
        LocalDateTime now = LocalDateTime.now();

        Order order1 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                now,
                now.plusHours(1),
                50,
                "yaya19"
        );

        Order order2 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                now.plusMinutes(30),
                now.plusHours(1).plusMinutes(30),
                50,
                "yayab19"
        );

        assertTrue(order1.overlapsWith(order2));
    }

    @Test
    void testOrderNoOverlap() {
        LocalDateTime now = LocalDateTime.now();

        Order order1 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                now,
                now.plusHours(1),
                50,
                "yaya19"
        );

        Order order2 = new Order(
                new Location(51.0, 4.0),
                Intensity.HIGH,
                now.plusHours(1).plusMinutes(1),
                now.plusHours(2),
                50,
                "yaya19"
        );

        assertFalse(order1.overlapsWith(order2));
    }
}
