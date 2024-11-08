package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.domain.Order;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.Intensity; // Import the enum
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteCreateOrder implements OrderRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteCreateOrder.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(SqliteCreateOrder.class);
    private static SqliteCreateOrder instance;

    // SQL Queries
    private static final String QRY_INSERT_ORDER = """
            INSERT INTO orders (latitude, longitude, intensity, starttime, endtime)
            VALUES (?, ?, ?, ?, ?);
            """;

    private static final String QRY_SELECT_ORDER_BY_LOCATION_AND_TIME = """
            SELECT orderId, latitude, longitude, intensity, starttime, endtime
            FROM orders
            WHERE latitude = ? AND longitude = ? AND starttime BETWEEN ? AND ?;
            """;

    private static final String QRY_SELECT_ORDER_BY_LOCATION = """
            SELECT orderId, latitude, longitude, intensity, starttime, endtime
            FROM orders
            WHERE latitude = ? AND longitude = ?;
            """;

    private final JdbcConnection jdbcConnection;

    private SqliteCreateOrder(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    public static SqliteCreateOrder initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteCreateOrder(jdbcConnection);
        return instance();
    }

    public static SqliteCreateOrder instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteCreateOrder has not been initialized");

        return instance;
    }

    @Override
    public Optional<Order> findByLocationAndTimeRange(Order order) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ORDER_BY_LOCATION_AND_TIME)) {

            statement.setDouble(1, order.getLocation().getLatitude());
            statement.setDouble(2, order.getLocation().getLongitude());
            statement.setString(3, order.getStartTime().toString());
            statement.setString(4, order.getEndTime().toString());

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // Assuming the columns match Order properties
                Location location = new Location(resultSet.getDouble("latitude"), resultSet.getDouble("longitude"));

                // Map stored string value to Intensity enum
                Intensity intensity = Intensity.valueOf(resultSet.getString("intensity")); // Assuming "intensity" is stored as a String

                Order foundOrder = new Order(location,
                        intensity,
                        resultSet.getTimestamp("starttime").toLocalDateTime(),
                        resultSet.getTimestamp("endtime").toLocalDateTime());
                return Optional.of(foundOrder);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve order by location and time range", e);
        }
        return Optional.empty();
    }

    @Override
    public void save(Order order) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_ORDER)) {
                Location location = order.getLocation();
                statement.setDouble(1, location.getLatitude());
                statement.setDouble(2, location.getLongitude());

                statement.setString(3, order.getIntensity().name());
                statement.setString(4, order.getStartTime().toString());
                statement.setString(5, order.getEndTime().toString());

                statement.executeUpdate();
            }

            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save order", e);
            throw new IllegalStateException("Failed to save order", e);
        }
    }

    @Override
    public List<Order> findByLocation(Location location) {
        List<Order> orders = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ORDER_BY_LOCATION)) {

            statement.setDouble(1, location.getLatitude());
            statement.setDouble(2, location.getLongitude());

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Location loc = new Location(resultSet.getDouble("latitude"), resultSet.getDouble("longitude"));

                Intensity intensity = Intensity.valueOf(resultSet.getString("intensity"));

                Order order = new Order(loc,
                        intensity,
                        resultSet.getTimestamp("starttime").toLocalDateTime(),
                        resultSet.getTimestamp("endtime").toLocalDateTime());
                orders.add(order);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve orders by location", e);
        }
        return orders;
    }
}
