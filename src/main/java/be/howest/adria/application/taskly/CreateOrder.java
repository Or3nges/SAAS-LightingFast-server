package be.howest.adria.application.taskly;

import be.howest.adria.application.contracts.repositories.OrderRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Order;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.Intensity;
import java.time.LocalDateTime;

public class CreateOrder implements UseCase<CreateOrderInput> {

    private final OrderRepository orderRepository;
    private final OutputPort<CreateOrderOutput> outputPort;

    public CreateOrder(OrderRepository orderRepository, OutputPort<CreateOrderOutput> outputPort) {
        this.orderRepository = orderRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CreateOrderInput input) {

        // Create Location from latitude and longitude
        Location location = new Location(input.getLatitude(), input.getLongitude());

        // Convert the String intensity to the corresponding Intensity enum
        Intensity intensity;
        try {
            intensity = Intensity.valueOf(input.getIntensity().toUpperCase());
        } catch (IllegalArgumentException e) {
            // Handle the case where the intensity string doesn't match any enum value
            intensity = Intensity.LOW; // Default to LOW intensity
        }

        // Create the start and end times from input
        LocalDateTime startTime = input.getStartingTime();
        LocalDateTime endTime = input.getEndTime(); // Ensure end time exists in CreateOrderInput

        // Create the Order object without orderId as it's auto-incremented
        Order order = new Order(location, intensity, startTime, endTime);

        // Save the order (which will trigger auto-increment of the orderId)
        orderRepository.save(order);

        // Return the order ID in the output
        outputPort.present(new CreateOrderOutput(order.getOrderId()));
    }
}
