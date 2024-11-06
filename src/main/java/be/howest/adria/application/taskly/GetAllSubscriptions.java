package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Subscription;

import java.util.List;

public class GetAllSubscriptions implements UseCase<Void> {

    private final SubscriptionRepository subscriptionRepository;
    private final OutputPort<GetAllSubscriptionsOutput> outputPort;

    public GetAllSubscriptions(SubscriptionRepository subscriptionRepository, OutputPort<GetAllSubscriptionsOutput> outputPort) {
        this.subscriptionRepository = subscriptionRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(Void input) {
        outputPort.present(new GetAllSubscriptionsOutput(subscriptionRepository.findAll()));
    }
}
