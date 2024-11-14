package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Order;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.Intensity;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class OrderMapper implements ResultSetMapper<Order> {

    private static final String ORDER_ID = "id";
    private static final String LOCATION_LATITUDE = "latitude";
    private static final String LOCATION_LONGITUDE = "longitude";
    private static final String INTENSITY = "intensity";
    private static final String START_TIME = "start_time";
    private static final String END_TIME = "end_time";
    private static final String DURATION = "duration";

    @Override
    public Order map(ResultSet resultSet) throws SQLException {
        if (resultSet.getString(ORDER_ID) == null)
            return null;

        String orderId = resultSet.getString(ORDER_ID);
        double latitude = resultSet.getDouble(LOCATION_LATITUDE);
        double longitude = resultSet.getDouble(LOCATION_LONGITUDE);
        Location location = new Location(latitude, longitude);
        Intensity intensity = Intensity.valueOf(resultSet.getString(INTENSITY)); // Assuming Intensity is an enum
        LocalDateTime startTime = resultSet.getTimestamp(START_TIME).toLocalDateTime();
        LocalDateTime endTime = resultSet.getTimestamp(END_TIME).toLocalDateTime();
        int duration = resultSet.getInt(DURATION);

        Order order = new Order(location, intensity, startTime, endTime);
        order.setOrderId(orderId);
        return order;
    }
}