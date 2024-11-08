package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Optional<Order> findByLocationAndTimeRange(Order order);

    void save(Order order);

    List<Order> findByLocation(Location location);

}
