package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.EventNotifier;
import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.application.contracts.repositories.SubscriptionRepository;
import be.howest.adria.application.contracts.repositories.UserRepository;
import be.howest.adria.application.contracts.repositories.CreateUserSubscriptionRepository;
import be.howest.adria.application.taskly.CreateOrder;
import be.howest.adria.application.taskly.CreateUser;
import be.howest.adria.application.taskly.CreateUserSubscription;
import be.howest.adria.application.taskly.GetAllSubscriptions;
import be.howest.adria.infrastructure.persistence.repositories.SqliteGetAllSubscriptions;
import be.howest.adria.infrastructure.persistence.repositories.SqliteOrderRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserSubscriptionRepository;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.CreateOrderController;
import be.howest.adria.infrastructure.webapi.controllers.CreateUserController;
import be.howest.adria.infrastructure.webapi.controllers.GetAllSubscriptionController;
import be.howest.adria.infrastructure.webapi.controllers.CreateUserSubscriptionController;
import be.howest.adria.infrastructure.webapi.presenters.CreateOrderPresenter;
import be.howest.adria.infrastructure.webapi.presenters.CreateUserPresenter;
import be.howest.adria.infrastructure.webapi.presenters.CreateUserSubscriptionPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetAllSubscriptionsPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.CreateOrderResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.CreateUserResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.CreateUserSubscriptionResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.GetSubscriptionsResponseHandler;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

import java.util.logging.Level;
import java.util.logging.Logger;

public class WebApiControllerFactory {
    private final EventNotifier event = PushServer.instance();
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private static final Logger LOGGER = Logger.getLogger(WebApiControllerFactory.class.getName());
    private final SubscriptionRepository subscriptionRepository = SqliteGetAllSubscriptions.instance();
    private final UserRepository userRepository = SqliteUserRepository.instance();
    private final OrderRepository orderRepository = SqliteOrderRepository.instance();
    private final CreateUserSubscriptionRepository userSubscriptionRepository = SqliteUserSubscriptionRepository.instance();

    public static WebApiControllerFactory instance() {
        return instance;
    }

    private WebApiControllerFactory() {}

    public Controller<Request> createController(String operationId, RoutingContext ctx) {
        LOGGER.log(Level.INFO, "Creating controller for operationId: {0}", operationId);
        switch (operationId) {
            case "GetAllSubscriptions":
                return createGetAllSubscriptionsController(ctx);
            case "CreateUser":
                return createCreateUserController(ctx);
            case "CreateOrder":
                return createCreateOrderController(ctx);
            case "CreateSubscription":
                return createCreateUserSubscriptionController(ctx);
            default:
                LOGGER.log(Level.SEVERE, "Unknown operationId: {0}", operationId);
                throw new IllegalArgumentException("Unknown operationId: " + operationId);
        }
    }

    private Controller<Request> createCreateUserController(RoutingContext ctx) {
        LOGGER.log(Level.INFO, "Creating CreateUserController");
        CreateUserResponseHandler responseHandler = new CreateUserResponseHandler(ctx);
        CreateUserPresenter outputPort = new CreateUserPresenter(responseHandler);
        CreateUser useCase = new CreateUser(userRepository, outputPort, event);
        return new CreateUserController(useCase);
    }

    private Controller<Request> createGetAllSubscriptionsController(RoutingContext ctx) {
        LOGGER.log(Level.INFO, "Creating GetAllSubscriptionController");
        GetSubscriptionsResponseHandler responseHandler = new GetSubscriptionsResponseHandler(ctx);
        GetAllSubscriptionsPresenter outputPort = new GetAllSubscriptionsPresenter(responseHandler);
        GetAllSubscriptions useCase = new GetAllSubscriptions(subscriptionRepository, outputPort);
        return new GetAllSubscriptionController(useCase);
    }

    private Controller<Request> createCreateOrderController(RoutingContext ctx) {
        LOGGER.log(Level.INFO, "Creating CreateOrderController");

        LOGGER.log(Level.INFO, "Creating CreateOrderResponseHandler");
        CreateOrderResponseHandler responseHandler = new CreateOrderResponseHandler(ctx);

        LOGGER.log(Level.INFO, "Creating CreateOrderPresenter");
        CreateOrderPresenter outputPort = new CreateOrderPresenter(responseHandler);

        LOGGER.log(Level.INFO, "Creating CreateOrder use case");
        CreateOrder useCase = new CreateOrder(orderRepository, outputPort);

        LOGGER.log(Level.INFO, "Returning new CreateOrderController");
        return new CreateOrderController(useCase);
    }

    private Controller<Request> createCreateUserSubscriptionController(RoutingContext ctx) {
        LOGGER.log(Level.INFO, "Creating CreateUserSubscriptionController");

        LOGGER.log(Level.INFO, "Creating CreateUserSubscriptionResponseHandler");
        CreateUserSubscriptionResponseHandler responseHandler = new CreateUserSubscriptionResponseHandler(ctx);

        LOGGER.log(Level.INFO, "Creating CreateUserSubscriptionPresenter");
        CreateUserSubscriptionPresenter outputPort = new CreateUserSubscriptionPresenter(responseHandler);

        LOGGER.log(Level.INFO, "Creating CreateUserSubscription use case");
        CreateUserSubscription useCase = new CreateUserSubscription(userRepository, userSubscriptionRepository, outputPort);

        LOGGER.log(Level.INFO, "Returning new CreateUserSubscriptionController");
        return new CreateUserSubscriptionController(useCase);
    }
}