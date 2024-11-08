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

        Location location = new Location(input.getLatitude(), input.getLongitude());

        Intensity intensity;
        try {
            intensity = Intensity.valueOf(input.getIntensity().toUpperCase());
        } catch (IllegalArgumentException e) {
            intensity = Intensity.LOW; // Default to LOW intensity
        }

        LocalDateTime startTime = input.getStartingTime();
        LocalDateTime endTime = input.getEndTime();

        Order order = new Order(location, intensity, startTime, endTime);

        orderRepository.save(order);

        // Return the order ID in the output
        outputPort.present(new CreateOrderOutput(order.getOrderId()));
    }
}
