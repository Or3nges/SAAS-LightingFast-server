package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.CreateUserSubscriptionRepository;
import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.User;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteUserSubscriptionRepository implements CreateUserSubscriptionRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteUserSubscriptionRepository.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(SqliteUserSubscriptionRepository.class);
    private static SqliteUserSubscriptionRepository instance;

    private static final String QRY_FIND_SUBSCRIPTION = """
            SELECT subscriptionId
            FROM subscriptions
            WHERE subscriptionType = ? AND subscriptionPlan = ?;
            """;

    private static final String QRY_UPDATE_USER_SUBSCRIPTION = """
            UPDATE users
            SET SubscriptionId = ?
            WHERE id = ?;
            """;

    private static final String QRY_FIND_SUBSCRIPTION_BY_ID = """
            SELECT *
            FROM subscriptions
            WHERE subscriptionId = ?;
            """;

    private final JdbcConnection jdbcConnection;

    private SqliteUserSubscriptionRepository(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    public static SqliteUserSubscriptionRepository initialize(JdbcConnection jdbcConnection) {
        if (instance != null)
            return instance;

        instance = new SqliteUserSubscriptionRepository(jdbcConnection);
        return instance;
    }

    public static SqliteUserSubscriptionRepository instance() {
        if (instance == null)
            throw new IllegalStateException("SqliteUserSubscriptionRepository has not been initialized");

        return instance;
    }

    @Override
    public void save(User user) {
        try (Connection connection = jdbcConnection.getConnection()) {
            connection.setAutoCommit(false);

            int subscriptionId = findSubscriptionId(connection, user.getSubscription().getSubscriptionType(), user.getSubscription().getSubscriptionPlan());
            updateUserSubscription(connection, user.getId().toString(), subscriptionId);

            connection.commit();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to save user subscription", e);
            throw new IllegalStateException("Failed to save user subscription", e);
        }
    }

    @Override
    public int getId(Subscription subscription) {
        return subscription.getSubscriptionId();
    }

    @Override
    public Subscription findById(String subscriptionId) {
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_FIND_SUBSCRIPTION_BY_ID)) {
            statement.setString(1, subscriptionId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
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
                    throw new SQLException("Subscription not found for the given ID");
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to find subscription by ID", e);
            throw new IllegalStateException("Failed to find subscription by ID", e);
        }
    }

    private int findSubscriptionId(Connection connection, String subscriptionType, String subscriptionPlan) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_FIND_SUBSCRIPTION)) {
            statement.setString(1, subscriptionType);
            statement.setString(2, subscriptionPlan);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("subscriptionId");
                } else {
                    throw new SQLException("Subscription not found for the given type and plan");
                }
            }
        }
    }

    private void updateUserSubscription(Connection connection, String userId, int subscriptionId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(QRY_UPDATE_USER_SUBSCRIPTION)) {
            statement.setInt(1, subscriptionId);
            statement.setString(2, userId);
            statement.executeUpdate();
        }
    }
}