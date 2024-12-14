package be.howest.adria.application.taskly;

import be.howest.adria.infrastructure.repositories.MockOrderRepository;
import be.howest.adria.application.contracts.usecases.MockOutputPort;
import be.howest.adria.domain.Intensity;
import be.howest.adria.domain.Subscription;
import be.howest.adria.infrastructure.shared.utils.IntensityException;
import be.howest.adria.infrastructure.shared.utils.OrderCreationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateOrderTest {

    private MockOrderRepository mockOrderRepository;
    private MockOutputPort<CreateOrderOutput> outputPort;
    private CreateOrder createOrder;

    @BeforeEach
    void setup() {
        mockOrderRepository = new MockOrderRepository();
        outputPort = new MockOutputPort<>();
        createOrder = new CreateOrder(mockOrderRepository, outputPort);
    }

    @Test
    void testExecute() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.HIGH, "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                50,
                LocalDateTime.now(),
                50,
                3600
        );

        // Act
        createOrder.execute(input);

        // Assert
        CreateOrderOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertTrue(Integer.parseInt(result.getOrderId()) > 0, "Order ID should be greater than 0");

        // Verify the order is saved in the repository
        assertEquals(1, mockOrderRepository.getOrders().size(), "Repository should contain one order");
    }

    @Test
    void testExecuteWithoutSubscription() {
        // Arrange
        UUID userId = UUID.randomUUID();
        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                50,
                LocalDateTime.now(),
                50,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(OrderCreationException.class, () -> createOrder.execute(input));
        assertEquals("User does not have a valid subscription", exception.getMessage());
    }

    @Test
    void testExecuteInvalidIntensity() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.HIGH, "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                0, // Invalid intensity
                LocalDateTime.now(),
                50,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(IntensityException.class, () -> createOrder.execute(input));
        assertEquals("Invalid intensity value", exception.getMessage());
    }

    @Test
    void testExecuteIntensityExceedsMaximum() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.HIGH, "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                101, // Intensity exceeds maximum
                LocalDateTime.now(),
                50,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(IntensityException.class, () -> createOrder.execute(input));
        assertEquals("Invalid intensity value", exception.getMessage());
    }

    @Test
    void testExecuteIntensityExceedsSubscriptionLevel() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.MEDIUM, "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                99, // Intensity exceeds subscription level
                LocalDateTime.now(),
                50,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(IntensityException.class, () -> createOrder.execute(input));
        assertEquals("Intensity value exceeds the maximum for the specified level", exception.getMessage());
    }

    @Test
    void testExecuteFailedToSaveOrder() {
        // Arrange
        UUID userId = UUID.randomUUID();
        Subscription subscription = new Subscription(1, "TypeA", "PlanA", 10, 100, Intensity.HIGH, "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        mockOrderRepository.addUserSubscription(userId, subscription);
        mockOrderRepository.setFailOnSave(true);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                50,
                LocalDateTime.now(),
                50,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(OrderCreationException.class, () -> createOrder.execute(input));
        assertEquals("Failed to save order for user ID: " + userId, exception.getMessage());
    }
}