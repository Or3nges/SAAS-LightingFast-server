package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.application.contracts.repositories.UserRepository;
import be.howest.adria.application.taskly.CreateOrder;
import be.howest.adria.application.taskly.CreateUser;
import be.howest.adria.application.taskly.GetAllSubscriptions;
import be.howest.adria.infrastructure.persistence.repositories.SqliteGetAllSubscriptions;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserRepository;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.CreateOrderController;
import be.howest.adria.infrastructure.webapi.controllers.CreateUserController;
import be.howest.adria.infrastructure.webapi.controllers.GetAllSubscriptionController;
import be.howest.adria.infrastructure.webapi.presenters.CreateOrderPresenter;
import be.howest.adria.infrastructure.webapi.presenters.CreateUserPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetAllSubscriptionsPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.CreateOrderResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.CreateUserResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.GetSubscriptionsResponseHandler;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final SubscriptionRepository subscriptionRepository = SqliteGetAllSubscriptions.instance();
    private final UserRepository userRepository = SqliteUserRepository.instance();

    public static WebApiControllerFactory instance() {
        return instance;
    }

    private WebApiControllerFactory() {}

    // This sonar smell will go away when you implement multiple controllers.
    public Controller<Request> createController(String operationId, RoutingContext ctx) {
        // This sonar smell will go away when you implement multiple controllers.
        switch (operationId) {
            case "GetAllSubscriptions":
                return createGetAllSubscriptionsController(ctx);
            case "CreateUser":
                return createCreateUserController(ctx);
            case "CreateOrder":
                return createCreateOrderController(ctx);
            default:
                throw new IllegalArgumentException("Unknown operationId: " + operationId);
        }

    }

    private Controller<Request> createCreateUserController(RoutingContext ctx) {
        CreateUserResponseHandler responseHandler = new CreateUserResponseHandler(ctx);
        CreateUserPresenter outputPort = new CreateUserPresenter(responseHandler);
        CreateUser useCase = new CreateUser(userRepository, outputPort);

        return new CreateUserController(useCase);
    }

    private Controller<Request> createGetAllSubscriptionsController(RoutingContext ctx) {
        GetSubscriptionsResponseHandler responseHandler = new GetSubscriptionsResponseHandler(ctx);
        GetAllSubscriptionsPresenter outputPort = new GetAllSubscriptionsPresenter(responseHandler);
        GetAllSubscriptions useCase = new GetAllSubscriptions(subscriptionRepository, outputPort);
        return new GetAllSubscriptionController(useCase);

    }

    private Controller<Request> createCreateOrderController(RoutingContext ctx) {
        CreateOrderResponseHandler responseHandler = new CreateOrderResponseHandler(ctx);
        CreateOrderPresenter outputPort = new CreateOrderPresenter(responseHandler);
        CreateOrder useCase = new CreateOrder(orderRepository, outputPort);

        return new CreateOrderController(useCase);
    }
}
