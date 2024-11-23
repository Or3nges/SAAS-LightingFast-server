package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.repositories.CreateUserSubscriptionRepository;
import be.howest.adria.application.contracts.repositories.UserRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.User;

import java.util.Optional;
import java.util.UUID;

public class CreateUserSubscription implements UseCase<CreateUserSubscriptionInput> {

    private final UserRepository userRepository;
    private final CreateUserSubscriptionRepository createUserSubscriptionRepository;
    private final OutputPort<CreateUserSubscriptionOutput> outputPort;

    public CreateUserSubscription(UserRepository userRepository, CreateUserSubscriptionRepository createUserSubscriptionRepository, OutputPort<CreateUserSubscriptionOutput> outputPort) {
        this.userRepository = userRepository;
        this.createUserSubscriptionRepository = createUserSubscriptionRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CreateUserSubscriptionInput input) {
        Optional<User> userOptional = userRepository.byId(UUID.fromString(input.getUserId()));
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("User not found");
        }

        User user = userOptional.get();
        Subscription subscription = createUserSubscriptionRepository.findById(input.getSubscriptionId());
        if (subscription == null) {
            throw new IllegalArgumentException("Subscription not found");
        }

        user.setSubscription(subscription);
        createUserSubscriptionRepository.save(user);
        outputPort.present(new CreateUserSubscriptionOutput(user.getId().toString()));
    }
}