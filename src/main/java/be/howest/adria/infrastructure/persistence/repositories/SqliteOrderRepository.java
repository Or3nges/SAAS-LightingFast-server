package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.domain.Order;
import be.howest.adria.domain.Subscription;
import be.howest.adria.infrastructure.persistence.repositories.mappers.OrderMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteOrderRepository implements OrderRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteOrderRepository.class.getName());
    private static SqliteOrderRepository instance;

    private static final String QRY_FIND_SUBSCRIPTION_BY_USER_ID = """
            SELECT s.*
            FROM subscriptions s
            JOIN users u ON s.subscriptionId = u.SubscriptionId
            WHERE u.id = ?;
            """;

    private static final String QRY_INSERT_ORDER = """
            INSERT INTO orders (latitude, longitude, intensity, startingtime, userid)
            VALUES (?, ?, ?, ?, ?);
            """;

    private static final String QRY_USER_EXISTS = """
            SELECT id
            FROM users
            WHERE id = ?;
            """;

    private final JdbcConnection jdbcConnection;
    private final OrderMapper orderMapper;

    private SqliteOrderRepository(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
        this.orderMapper = new OrderMapper();
    }

    public static SqliteOrderRepository initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteOrderRepository(jdbcConnection);
        return instance;
    }

    public static SqliteOrderRepository instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteOrderRepository has not been initialized");
        return instance;
    }

    @Override
    public Subscription findSubscriptionByUserId(UUID userId) {
        LOGGER.log(Level.INFO, "Executing query to find subscription by user ID: {0}", userId);
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_SUBSCRIPTION_BY_USER_ID)) {
            statement.setString(1, userId.toString());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    LOGGER.log(Level.INFO, "Found subscription for user ID: {0}", userId);
                    return new Subscription(
                            resultSet.getInt("subscriptionId"),
                            resultSet.getString("subscriptionType"),
                            resultSet.getString("subscriptionPlan"),
                            resultSet.getInt("hours"),
                            resultSet.getInt("range"),
                            resultSet.getString("intensity"),
                            resultSet.getString("extraInformation"),
                            resultSet.getString("requestInformation"),
                            resultSet.getString("subscriptionSupport"),
                            resultSet.getBigDecimal("price")
                    );
                } else {
                    throw new SQLException("Subscription not found for the given user ID");
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to find subscription by user ID: {0}", userId);
            throw new IllegalStateException("Failed to find subscription by user ID", e);
        }
    }

    @Override
    public void save(Order order) {
        LOGGER.log(Level.INFO, "Executing query to save order: {0}", order);
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement insertOrderStatement = connection.prepareStatement(QRY_INSERT_ORDER)) {

            insertOrderStatement.setDouble(1, order.getLocation().getLatitude());
            insertOrderStatement.setDouble(2, order.getLocation().getLongitude());
            insertOrderStatement.setString(3, order.getIntensity().name());
            insertOrderStatement.setTimestamp(4, java.sql.Timestamp.valueOf(order.getStartTime()));
            insertOrderStatement.setString(5, order.getUserId());

            int rowsInserted = insertOrderStatement.executeUpdate();
            LOGGER.log(Level.INFO, "Order saved successfully, rows inserted: {0}", rowsInserted);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save order: {0}", order);
            throw new IllegalStateException("Failed to save order", e);
        }
    }

    public boolean userExists(String userId) {
        LOGGER.log(Level.INFO, "Executing query to check if user exists: {0}", userId);
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_USER_EXISTS)) {
            statement.setString(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                boolean exists = resultSet.next();
                LOGGER.log(Level.INFO, "User exists: {0}", exists);
                return exists;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to check if user exists: {0}", userId);
            throw new IllegalStateException("Failed to check if user exists", e);
        }
    }
}