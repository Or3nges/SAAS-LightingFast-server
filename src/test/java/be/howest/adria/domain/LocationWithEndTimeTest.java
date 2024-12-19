package be.howest.adria.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LocationWithEndTimeTest {

    private double latitude;
    private double longitude;
    private LocalDateTime endTime;
    private LocationWithEndTime locationWithEndTime;

    @BeforeEach
    void setUp() {
        latitude = 51.051;
        longitude = 3.717;
        endTime = LocalDateTime.of(2024, 12, 15, 10, 30);
        locationWithEndTime = new LocationWithEndTime(latitude, longitude, endTime);
    }

    @Test
    void testConstructor() {
        assertEquals(latitude, locationWithEndTime.getLatitude());
        assertEquals(longitude, locationWithEndTime.getLongitude());
        assertEquals(endTime, locationWithEndTime.getEndTime());
    }

    @Test
    void testGetLatitude() {
        assertEquals(latitude, locationWithEndTime.getLatitude());
    }

    @Test
    void testGetLongitude() {
        assertEquals(longitude, locationWithEndTime.getLongitude());
    }

    @Test
    void testGetEndTime() {
        assertEquals(endTime, locationWithEndTime.getEndTime());
    }
}