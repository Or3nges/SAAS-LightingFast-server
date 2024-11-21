package be.howest.adria.application.taskly;

public class CreateUserSubscriptionInput {
    private final String userId;
    private final int subscriptionId;

    public CreateUserSubscriptionInput(String userId, int subscriptionId) {
        this.userId = userId;
        this.subscriptionId = subscriptionId;
    }

    public String getUserId() {
        return userId;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }
}