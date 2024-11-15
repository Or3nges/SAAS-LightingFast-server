package be.howest.adria.application.taskly;

public class CreateUserSubscriptionInput {
    private final String userId;
    private final String subscriptionId;

    public CreateUserSubscriptionInput(String userId, String subscriptionId) {
        this.userId = userId;
        this.subscriptionId = subscriptionId;
    }

    public String getUserId() {
        return userId;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }
}