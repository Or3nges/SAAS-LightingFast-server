package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Order;
import be.howest.adria.domain.Subscription;

import java.util.UUID;

public interface OrderRepository {
    void save(Order order);
    Subscription findSubscriptionByUserId(UUID userId);
    Subscription findSubscriptionById(int subscriptionId);
}