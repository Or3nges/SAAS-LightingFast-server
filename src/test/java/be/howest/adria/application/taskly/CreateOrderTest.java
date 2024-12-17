package be.howest.adria.application.taskly;

import be.howest.adria.infrastructure.repositories.MockOrderRepository;
import be.howest.adria.application.contracts.usecases.MockOutputPort;
import be.howest.adria.domain.Intensity;
import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.SubscriptionDetails;
import be.howest.adria.infrastructure.shared.utils.IntensityException;
import be.howest.adria.infrastructure.shared.utils.OrderCreationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.stream.Stream;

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
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Basic Plan", 30, 50, Intensity.LOW);
        Subscription subscription = new Subscription(1, details, "Suitable for personal use", "Request light for small locations", "Basic Subscription", BigDecimal.valueOf(500.00));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                10,
                LocalDateTime.now(),
                20,
                3600
        );

        // Act
        createOrder.execute(input);

        // Assert
        CreateOrderOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertTrue(Integer.parseInt(result.getOrderId()) > 0, "Order ID should be greater than 0");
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
                10,
                LocalDateTime.now(),
                20,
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
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Basic Plan", 30, 50, Intensity.LOW);
        Subscription subscription = new Subscription(1, details, "Suitable for personal use", "Request light for small locations", "Basic Subscription", BigDecimal.valueOf(500.00));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                0, // Invalid intensity
                LocalDateTime.now(),
                20,
                3600
        );

        // Act & Assert
        Exception exception = assertThrows(IntensityException.class, () -> createOrder.execute(input));
        assertEquals("Invalid intensity value", exception.getMessage());
    }

    @ParameterizedTest
    @MethodSource("provideValidOrderInputs")
    void testExecuteValidOrderWithinSubscriptionLevel(CreateOrderInput input, Subscription subscription) {
        // Arrange
        UUID userId = input.getUserId();
        mockOrderRepository.addUserSubscription(userId, subscription);

        // Act
        createOrder.execute(input);

        // Assert
        CreateOrderOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertTrue(Integer.parseInt(result.getOrderId()) > 0, "Order ID should be greater than 0");
        assertEquals(1, mockOrderRepository.getOrders().size(), "Repository should contain one order");
    }

    private static Stream<Arguments> provideValidOrderInputs() {
        return Stream.of(
                Arguments.of(
                        new CreateOrderInput(UUID.randomUUID(), 37.7749, -122.4194, 50, LocalDateTime.now(), 50, 3600),
                        new Subscription(2, new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM), "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00))
                ),
                Arguments.of(
                        new CreateOrderInput(UUID.randomUUID(), 37.7749, -122.4194, 50, LocalDateTime.now(), 50, 3600),
                        new Subscription(2, new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM), "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00))
                ),
                Arguments.of(
                        new CreateOrderInput(UUID.randomUUID(), 37.7749, -122.4194, 50, LocalDateTime.now(), 50, 3600),
                        new Subscription(2, new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM), "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00))
                )
        );
    }

    @Test
    void testExecuteUnlimitedSubscriptionDuration() {
        // Arrange
        UUID userId = UUID.randomUUID();
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Premium Plan", -1, 150, Intensity.HIGH);
        Subscription subscription = new Subscription(3, details, "Customized scheduling and intensity control.", "Full control over light requests, including large spaces.", "24/24 Support", BigDecimal.valueOf(3000.00));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749,
                -122.4194,
                50,
                LocalDateTime.now(),
                50,
                7200 // Duration exceeds typical limit but should be allowed for unlimited subscription
        );

        // Act
        createOrder.execute(input);

        // Assert
        CreateOrderOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertTrue(Integer.parseInt(result.getOrderId()) > 0, "Order ID should be greater than 0");
        assertEquals(1, mockOrderRepository.getOrders().size(), "Repository should contain one order");
    }

    @Test
    void testExecuteIntensityExceedsMaximum() {
        // Arrange
        UUID userId = UUID.randomUUID();
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM);
        Subscription subscription = new Subscription(2, details, "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00));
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
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM);
        Subscription subscription = new Subscription(2, details, "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00));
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
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM);
        Subscription subscription = new Subscription(2, details, "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00));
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

    @Test
    void testRangeExceedsMaximum() {
        // Arrange
        UUID userId = UUID.randomUUID();
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Basic Plan", 30, 50, Intensity.LOW);
        Subscription subscription = new Subscription(1, details, "Suitable for personal use", "Request light for small locations", "Basic Subscription", BigDecimal.valueOf(500.00));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749, // Latitude
                -122.4194, // Longitude
                10, // Intensity
                LocalDateTime.now(), // Start time
                200, // Range exceeds maximum
                3600 // Duration
        );

        // Act & Assert
        assertThrows(OrderCreationException.class, () -> createOrder.execute(input));
    }

    @Test
    void testDurationExceedsMaximum() {
        // Arrange
        UUID userId = UUID.randomUUID();
        SubscriptionDetails details = new SubscriptionDetails("Individual User", "Standard Plan", 100, 100, Intensity.MEDIUM);
        Subscription subscription = new Subscription(2, details, "Adjustable intensity.", "Accept/Refuse light requests sent by others.", "Premium Support", BigDecimal.valueOf(1500.00));
        mockOrderRepository.addUserSubscription(userId, subscription);

        CreateOrderInput input = new CreateOrderInput(
                userId,
                37.7749, // Latitude
                -122.4194, // Longitude
                20, // Range
                LocalDateTime.now(), // Start time
                20, // Intensity
                720000 // Duration exceeds maximum
        );

        // Act & Assert
        assertThrows(OrderCreationException.class, () -> createOrder.execute(input));
    }
}