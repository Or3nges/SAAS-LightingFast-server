package be.howest.adria.application;

import be.howest.adria.application.shared.MockCreateUserSubscriptionRepository;
import be.howest.adria.application.shared.MockOutputPort;
import be.howest.adria.application.shared.MockUserRepository;
import be.howest.adria.application.taskly.CreateUserSubscription;
import be.howest.adria.application.taskly.CreateUserSubscriptionInput;
import be.howest.adria.application.taskly.CreateUserSubscriptionOutput;
import be.howest.adria.domain.Subscription;
import be.howest.adria.domain.User;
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
        // Initialize mocks before each test
        mockUserRepository = new MockUserRepository();
        mockCreateUserSubscriptionRepository = new MockCreateUserSubscriptionRepository();
        outputPort = new MockOutputPort<>();
    }

    @Test
    void testCreateUserSubscription() {
        // Arrange
        UUID userId = UUID.randomUUID();
        int subscriptionId = 1;

        // Add user and subscription to mock repositories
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

        // Assert
        CreateUserSubscriptionOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertEquals(subscriptionId, result.getSubscriptionId(), "Subscription ID should match");

        // Verify the user's subscription was updated
        User updatedUser = mockUserRepository.getUserById(userId);
        assertNotNull(updatedUser, "User should exist in the repository");
        assertNotNull(updatedUser.getSubscription(), "User's subscription should be updated");
        assertEquals(subscriptionId, updatedUser.getSubscription().getSubscriptionId(), "Updated subscription ID should match");
    }
}
