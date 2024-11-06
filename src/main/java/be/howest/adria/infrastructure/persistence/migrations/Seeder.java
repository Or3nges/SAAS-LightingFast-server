package be.howest.adria.infrastructure.persistence.migrations;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;

public class Seeder {
    // Define the repositories
    private final SubscriptionRepository subscriptionRepository;


    public Seeder(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public void seed() {
    }
}
