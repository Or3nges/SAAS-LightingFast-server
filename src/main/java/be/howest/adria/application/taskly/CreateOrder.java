package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.Order;
import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.Intensity;
import be.howest.adria.infrastructure.shared.utils.OrderCreationException;

import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreateOrder implements UseCase<CreateOrderInput> {

    private static final Logger LOGGER = Logger.getLogger(CreateOrder.class.getName());

    private final OrderRepository orderRepository;
    private final OutputPort<CreateOrderOutput> outputPort;

    public CreateOrder(OrderRepository orderRepository, OutputPort<CreateOrderOutput> outputPort) {
        this.orderRepository = orderRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CreateOrderInput input) {
        LOGGER.log(Level.INFO, "Executing CreateOrder with input: {0}", input);

        UUID userId = input.getUserId();
        LOGGER.log(Level.INFO, "User ID: {0}", userId);

        Subscription subscription = orderRepository.findSubscriptionByUserId(userId);
        if (subscription == null) {
            LOGGER.log(Level.SEVERE, "User does not have a valid subscription: {0}", userId);
            throw new OrderCreationException("User does not have a valid subscription");
        }
        LOGGER.log(Level.INFO, "Subscription found: {0}", subscription);

        if (!Intensity.isValidIntensity(input.getIntensity())) {
            LOGGER.log(Level.SEVERE, "Invalid intensity value: {0}", input.getIntensity());
            throw new OrderCreationException("Invalid intensity value");
        }

        Intensity intensityLevel = Intensity.getIntensityLevel(input.getIntensity());
        if (!Intensity.isWithinMaxIntensity(input.getIntensity(), intensityLevel)) {
            LOGGER.log(Level.SEVERE, "Intensity value {0} exceeds the maximum for level {1}", new Object[]{input.getIntensity(), intensityLevel});
            throw new OrderCreationException("Intensity value exceeds the maximum for the specified level");
        }

        Order order = new Order(
                new Location(input.getLatitude(), input.getLongitude()),
                intensityLevel,
                input.getStartingTime(),
                input.getStartingTime().plusSeconds(input.getDuration()),
                input.getRange(),
                userId.toString()
        );
        LOGGER.log(Level.INFO, "Order created: {0}", order);

        try {
            orderRepository.save(order);
            LOGGER.log(Level.INFO, "Order saved to repository");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to save order: {0}", new Object[]{order});
            throw new OrderCreationException("Failed to save order for user ID: " + userId, e);
        }

        int orderId = orderRepository.findOrderId(order);
        outputPort.present(new CreateOrderOutput(String.valueOf(orderId)));
        LOGGER.log(Level.INFO, "CreateOrder execution completed for user ID: {0}", userId);
    }
}