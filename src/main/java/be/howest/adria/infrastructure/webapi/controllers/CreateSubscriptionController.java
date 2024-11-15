package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class CreateSubscriptionController implements Controller<Request> {

    private final UseCase<Void> createSubscriptionUseCase;

    public CreateSubscriptionController(UseCase<Void> createSubscriptionUseCase) {
        this.createSubscriptionUseCase = createSubscriptionUseCase;
    }

    @Override
    public void handle(Request request) {
        createSubscriptionUseCase.execute(null);
    }

}
