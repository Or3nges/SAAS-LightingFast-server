package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.taskly.GetAllSubscriptionsOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetAllSubscriptionsPresenter implements OutputPort<GetAllSubscriptionsOutput> {

    private final ResponseHandler<GetAllSubscriptionsOutput> responseHandler;

    public GetAllSubscriptionsPresenter(ResponseHandler<GetAllSubscriptionsOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetAllSubscriptionsOutput data) {
        responseHandler.handle(data);
    }
}
