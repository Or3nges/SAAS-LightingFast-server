package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.domain.Order;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteCreateOrder implements OrderRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteCreateOrder.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(SqliteCreateOrder.class);
    private static SqliteCreateOrder instance;

    private static final String QRY_INSERT_ORDER = """
            INSERT INTO orders (latitude, longitude, intensity, startingtime, userid)
            VALUES (?, ?, ?, ?, ?);
            """;

    private static final String QRY_BY_ID = """
            SELECT orderId, latitude, longitude, intensity, startingtime, userid
            FROM orders
            WHERE orderId = ?;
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
    public Optional<Order> byId(UUID orderId) {
        // Placeholder for retrieving an order by its ID.
        // Implement if needed, based on your application's requirements.
        return Optional.empty();
    }

    @Override
    public void save(Order order) {
        try (Connection connection = jdbcConnection.getConnection()) {
            // Begin transaction
            connection.setAutoCommit(false);

            try (PreparedStatement statement = connection.prepareStatement(QRY_INSERT_ORDER)) {
                statement.setDouble(1, order.Location.getLatitude()); //.Location
                statement.setDouble(2, order.getLongitude());
                statement.setString(3, order.getIntensity());
                statement.setString(4, order.getStartingTime().toString());
                statement.setString(5, order.getUserId().toString());

                statement.executeUpdate();
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save order", e);
            throw new IllegalStateException("Failed to save order", e);
        }
    }
}