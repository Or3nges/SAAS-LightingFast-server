package be.howest.adria.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private final UUID id;
    private List<Order> orders;
    private int secondsOfUsedTime;
    private Subscription subscription;

    private User(UUID id, Subscription subscription) {
        this.id = id;
        this.subscription = subscription;
        this.orders = new ArrayList<>();
        this.secondsOfUsedTime = 0;
    }

    public static User create() {
        return new User(UUID.randomUUID(), null);
    }

    public static User create(Subscription subscription) {
        return new User(UUID.randomUUID(), subscription);
    }

    public static User create(UUID id, Subscription subscription) {
        return new User(id, subscription);
    }

    public UUID getId() {
        return id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public int getSecondsOfUsedTime() {
        return secondsOfUsedTime;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public void setSubscriptionId(int subscriptionId) {
        if (this.subscription == null) {
            this.subscription = new Subscription(subscriptionId);
        } else {
            this.subscription.setSubscriptionId(subscriptionId);
        }
    }

    public int getRemainingAllowedTimeInSeconds() {
        if (subscription == null) {
            return 0;
        }
        int maxAllowedSeconds = (subscription.getHours() * 3600);
        return Math.max(0, maxAllowedSeconds - secondsOfUsedTime);
    }

    public boolean addOrder(Order newOrder) {
        if (canCreateOrder(newOrder)) {
            orders.add(newOrder);
            return true;
        }
        return false;
    }

    private boolean canCreateOrder(Order newOrder) {
        return getRemainingAllowedTimeInSeconds() >= newOrder.getDurationSeconds() &&
                !hasOverlappingOrder(newOrder);
    }

    private boolean hasOverlappingOrder(Order newOrder) {
        for (Order order : orders) {
            if (order.getLocation().equals(newOrder.getLocation()) && order.overlapsWith(newOrder)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "User{" +
                "orders=" + orders +
                ", id=" + id +
                ", subscription=" + subscription +
                '}';
    }
}