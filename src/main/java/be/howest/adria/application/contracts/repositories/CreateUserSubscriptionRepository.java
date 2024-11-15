package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.User;

public interface CreateUserSubscriptionRepository {
    void save(User user);
    int getId(Subscription subscription);
    Subscription findById(String subscriptionId);
}