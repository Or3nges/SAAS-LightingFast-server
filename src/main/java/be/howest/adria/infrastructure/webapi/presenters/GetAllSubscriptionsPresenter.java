package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.taskly.GetAllSubscriptionsOutput;
import be.howest.adria.domain.Subscription;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

import java.util.ArrayList;
import java.util.List;

public class GetAllSubscriptionsPresenter implements OutputPort<GetAllSubscriptionsOutput> {

    private final ResponseHandler<List<Subscription>> responseHandler;

    public GetAllSubscriptionsPresenter(ResponseHandler<List<Subscription>> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetAllSubscriptionsOutput data) {
        responseHandler.handle(data.getSubscriptions());
    }
}
