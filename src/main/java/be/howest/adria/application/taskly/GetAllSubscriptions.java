package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Subscription;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class GetAllSubscriptions{

    private final SubscriptionRepository subscriptionRepository;
    private final OutputPort<List<Subscription>> outputPort;

    public GetAllSubscriptions(SubscriptionRepository subscriptionRepository, OutputPort outputPort) {
        this.subscriptionRepository = subscriptionRepository;
        this.outputPort = outputPort;
    }

    public void execute() {
        outputPort.present(subscriptionRepository.findAll());
    }


}
