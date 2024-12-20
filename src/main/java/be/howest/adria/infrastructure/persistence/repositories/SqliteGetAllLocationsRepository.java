package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.LocationsRepository;
import be.howest.adria.domain.LocationWithEndTime;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationWithEndTimeMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.DoubleEndedQueue;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.shared.utils.LogLauncher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteGetAllLocationsRepository implements LocationsRepository {
    private static final Logger LOGGER = Logger.getLogger(SqliteGetAllLocationsRepository.class.getName());
    private static LocationsRepository instance;
    private final JdbcConnection jdbcConnection;
    private final LocationWithEndTimeMapper mapper;

    private static final String QRY_SELECT_ALL_LOCATIONS = """
    SELECT latitude, longitude, endTime
    FROM orders
    """;

    private SqliteGetAllLocationsRepository(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
        this.mapper = new LocationWithEndTimeMapper();
    }

    @Override
    public Deque<LocationWithEndTime> getAllLocations() {
        DoubleEndedQueue<LocationWithEndTime> locations = new DoubleEndedQueue<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ALL_LOCATIONS, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
             ResultSet resultSet = statement.executeQuery()) {

            processResultSet(resultSet, locations);

        } catch (Exception e) {
            handleException(e);
        }
        return locations.getDeque();
    }

    private void processResultSet(ResultSet resultSet, DoubleEndedQueue<LocationWithEndTime> locations) throws SQLException {
        while (resultSet.next()) {
            LocationWithEndTime location1 = mapper.map(resultSet);
            if (resultSet.next()) {
                LocationWithEndTime location2 = mapper.map(resultSet);
                locations.addBothSides(location1, location2);
            } else {
                locations.getDeque().add(location1);
            }
        }
    }

    private void handleException(Exception e) {
        throw new LogLauncher("Could not retrieve locations from database", e, LOGGER, Level.SEVERE);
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