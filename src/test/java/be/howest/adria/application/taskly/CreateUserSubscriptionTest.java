package be.howest.adria.application.taskly;

import be.howest.adria.domain.User;
import be.howest.adria.infrastructure.repositories.MockCreateUserSubscriptionRepository;
import be.howest.adria.application.contracts.usecases.MockOutputPort;
import be.howest.adria.infrastructure.repositories.MockUserRepository;
import be.howest.adria.domain.Subscription;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateUserSubscriptionTest {

    private MockUserRepository mockUserRepository;
    private MockCreateUserSubscriptionRepository mockCreateUserSubscriptionRepository;
    private MockOutputPort<CreateUserSubscriptionOutput> outputPort;

    @BeforeEach
    void setup() {
        mockUserRepository = new MockUserRepository();
        mockCreateUserSubscriptionRepository = new MockCreateUserSubscriptionRepository();
        outputPort = new MockOutputPort<>();
    }

    @Test
    void testCreateUserSubscription() {
        // Arrange
        UUID userId = UUID.randomUUID();
        int subscriptionId = 1;
        mockUserRepository.addUser(userId, null);
        mockCreateUserSubscriptionRepository.addSubscription(new Subscription(subscriptionId));
        CreateUserSubscriptionInput input = new CreateUserSubscriptionInput(userId.toString(), subscriptionId);
        CreateUserSubscription useCase = new CreateUserSubscription(
                mockUserRepository,
                mockCreateUserSubscriptionRepository,
                outputPort
        );

        // Act
        useCase.execute(input);
        CreateUserSubscriptionOutput result = outputPort.getOutput();
        User updatedUser = mockUserRepository.getUserById(userId);

        // Assert
        assertNotNull(result, "Output should not be null");
        assertEquals(subscriptionId, result.getSubscriptionId(), "Subscription ID should match");
        assertNotNull(updatedUser, "User should exist in the repository");
        assertNotNull(updatedUser.getSubscription(), "User's subscription should be updated");
        assertEquals(subscriptionId, updatedUser.getSubscription().getSubscriptionId(), "Updated subscription ID should match");
    }

    @Test
    void testUserNotFound() {
        // Arrange
        UUID userId = UUID.randomUUID();
        int subscriptionId = 1;
        CreateUserSubscriptionInput input = new CreateUserSubscriptionInput(userId.toString(), subscriptionId);
        CreateUserSubscription useCase = new CreateUserSubscription(
                mockUserRepository,
                mockCreateUserSubscriptionRepository,
                outputPort
        );

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void testSubscriptionNotFound() {
        // Arrange
        UUID userId = UUID.randomUUID();
        int subscriptionId = 1;
        mockUserRepository.addUser(userId, null);
        CreateUserSubscriptionInput input = new CreateUserSubscriptionInput(userId.toString(), subscriptionId);
        CreateUserSubscription useCase = new CreateUserSubscription(
                mockUserRepository,
                mockCreateUserSubscriptionRepository,
                outputPort
        );

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
        assertEquals("Subscription not found", exception.getMessage());
    }
}