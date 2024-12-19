package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.LocationsRepository;
import be.howest.adria.domain.LocationWithEndTime;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.shared.utils.LogLauncher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteGetAllLocationsRepository implements LocationsRepository {
    private static final Logger LOGGER = Logger.getLogger(SqliteGetAllLocationsRepository.class.getName());
    private static LocationsRepository instance;
    private final JdbcConnection jdbcConnection;

    private static final String QRY_SELECT_ALL_LOCATIONS = """
    SELECT latitude, longitude, endTime
    FROM orders
    """;

    private SqliteGetAllLocationsRepository(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    @Override
    public Deque<LocationWithEndTime> getAllLocations() {
        Deque<LocationWithEndTime> locations = new ArrayDeque<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ALL_LOCATIONS)) {

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                LocationWithEndTime location = new LocationWithEndTime(
                        resultSet.getDouble("latitude"),
                        resultSet.getDouble("longitude"),
                        resultSet.getTimestamp("endTime").toLocalDateTime()                );
                locations.add(location);
            }

        } catch (Exception e) {
            throw new LogLauncher("Could not retrieve locations from database", e, LOGGER, Level.SEVERE);
        }
        return locations;
    }

    public static LocationsRepository initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteGetAllLocationsRepository(jdbcConnection);
        return instance;
    }

    public static LocationsRepository instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteGetAllLocationsRepository has not been initialized");

        return instance;
    }
}