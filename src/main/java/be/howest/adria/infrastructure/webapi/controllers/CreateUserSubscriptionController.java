package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.taskly.CreateUserSubscription;
import be.howest.adria.application.taskly.CreateUserSubscriptionInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import be.howest.adria.main.factories.WebApiControllerFactory;

import java.util.logging.Level;
import java.util.logging.Logger;



public class CreateUserSubscriptionController implements Controller<Request> {

    private final CreateUserSubscription createSubscriptionUseCase;

    private static final Logger LOGGER = Logger.getLogger(CreateUserSubscriptionController.class.getName());

    public CreateUserSubscriptionController(CreateUserSubscription createSubscriptionUseCase) {
        this.createSubscriptionUseCase = createSubscriptionUseCase;
    }

    @Override
    public void handle(Request request) {
        String userId = request.pathParam("userId");
        String subscriptionId = request.pathParam("subscriptionId");

        if (userId == null || subscriptionId == null) {
            LOGGER.log(Level.SEVERE, "Missing required path parameters: userId or subscriptionId");
            throw new IllegalArgumentException("Missing required path parameters: userId or subscriptionId");
        }

        LOGGER.log(Level.INFO, "userId: {0}", userId);
        LOGGER.log(Level.INFO, "subscriptionId: {0}", subscriptionId);

        CreateUserSubscriptionInput input = new CreateUserSubscriptionInput(userId, subscriptionId);

        createSubscriptionUseCase.execute(input);
    }
}