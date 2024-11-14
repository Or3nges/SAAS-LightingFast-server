package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Order;
import java.util.List;

public interface OrderRepository {
    List<Order> findAll();
    void save(Order order);

}