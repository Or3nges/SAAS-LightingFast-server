package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.domain.Subscription;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteGetAllSubscriptions implements SubscriptionRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteGetAllSubscriptions.class.getName());
    private static SubscriptionRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Subscription> subscriptionMapper;

    private static final String QRY_SELECT_ALL_SUBSCRIPTIONS = "SELECT * FROM subscriptions";

    public SqliteGetAllSubscriptions(JdbcConnection jdbcConnection, ResultSetMapper<Subscription> subscriptionMapper) {
        this.jdbcConnection = jdbcConnection;
        this.subscriptionMapper = subscriptionMapper;
    }

    @Override
    public List<Subscription> findAll() {
        List<Subscription> subscriptions = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ALL_SUBSCRIPTIONS)) {

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                subscriptions.add(subscriptionMapper.map(resultSet));
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Could not retrieve subscriptions from database", e);
            throw new IllegalStateException("Could not retrieve subscriptions from database", e);
        }
        return subscriptions;
    }

    public static SubscriptionRepository initialize(JdbcConnection jdbcConnection, ResultSetMapper<Subscription> subscriptionMapper) {
        if(instance != null)
            return instance;
xx
        instance = new SqliteGetAllSubscriptions(jdbcConnection, subscriptionMapper);
        return instance();
    }

    public static SubscriptionRepository instance() {
        if (instance == null) {
            throw new IllegalStateException("Repository is not initialized");
        }
        return instance;
    }
}