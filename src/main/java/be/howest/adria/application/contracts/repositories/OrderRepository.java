package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Order;
import be.howest.adria.domain.Location;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Optional<Order> findByLocationAndTimeRange(Order order); // This matches the method in the repository.

    void save(Order order);

    List<Order> findByLocation(Location location);
}
