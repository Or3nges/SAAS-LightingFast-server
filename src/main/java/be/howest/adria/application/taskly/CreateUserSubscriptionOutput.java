package be.howest.adria.application.taskly;

public class CreateUserSubscriptionOutput {

    private final String subscriptionId;

    public CreateUserSubscriptionOutput(String subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }
}
