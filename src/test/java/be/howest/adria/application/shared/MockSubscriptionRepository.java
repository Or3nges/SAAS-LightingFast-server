package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.domain.Subscription;

import java.util.ArrayList;
import java.util.List;

public class MockSubscriptionRepository implements SubscriptionRepository {
    private final List<Subscription> subscriptions = new ArrayList<>();

    @Override
    public List<Subscription> findAll() {
        return new ArrayList<>(subscriptions);
    }

    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    public void clearSubscriptions() {
        subscriptions.clear();
    }
}