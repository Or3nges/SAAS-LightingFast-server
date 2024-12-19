package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.LocationWithEndTime;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class LocationWithEndTimeMapper implements ResultSetMapper<LocationWithEndTime> {

    private static final String LATITUDE = "latitude";
    private static final String LONGITUDE = "longitude";
    private static final String END_TIME = "endTime";

    @Override
    public LocationWithEndTime map(ResultSet resultSet) throws SQLException {
        double latitude = resultSet.getDouble(LATITUDE);
        double longitude = resultSet.getDouble(LONGITUDE);
        LocalDateTime endTime = resultSet.getTimestamp(END_TIME).toLocalDateTime();

        return new LocationWithEndTime(latitude, longitude, endTime);
    }
}