package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.taskly.CreateUserSubscription;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class CreateUserSubscriptionController implements Controller<Request> {

    private final CreateUserSubscription createSubscriptionUseCase;

    public CreateUserSubscriptionController(CreateUserSubscription createSubscriptionUseCase) {
        this.createSubscriptionUseCase = createSubscriptionUseCase;
    }

    @Override
    public void handle(Request request) {
        createSubscriptionUseCase.execute(null);
    }
}
