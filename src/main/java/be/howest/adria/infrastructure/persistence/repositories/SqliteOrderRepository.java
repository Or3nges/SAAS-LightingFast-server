package be.howest.adria.infrastructure.persistence.repositories;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.domain.Order;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ResultSetMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SqliteOrderRepository implements OrderRepository {

    private static final Logger LOGGER = Logger.getLogger(SqliteOrderRepository.class.getName());
    private static OrderRepository instance;
    private final JdbcConnection jdbcConnection;
    private final ResultSetMapper<Order> orderMapper;

    private static final String QRY_SELECT_ALL_ORDERS = "SELECT * FROM orders";

    public SqliteOrderRepository(JdbcConnection jdbcConnection, ResultSetMapper<Order> orderMapper) {
        this.jdbcConnection = jdbcConnection;
        this.orderMapper = orderMapper;
    }

    @Override
    public List<Order> findAll() {
        List<Order> orders = new ArrayList<>();
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(QRY_SELECT_ALL_ORDERS)) {

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                orders.add(orderMapper.map(resultSet));
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Could not retrieve orders from database", e);
            throw new IllegalStateException("Could not retrieve orders from database", e);
        }
        return orders;
    }

    public static OrderRepository initialize(JdbcConnection jdbcConnection, ResultSetMapper<Order> orderMapper) {
        if(instance != null)
            return instance;

        instance = new SqliteOrderRepository(jdbcConnection, orderMapper);
        return instance;
    }

    public static OrderRepository instance() {
        if (instance == null) {
            throw new IllegalStateException("Repository is not initialized");
        }
        return instance;
    }
}