package be.howest.adria.application;

import be.howest.adria.application.shared.MockOutputPort;
import be.howest.adria.application.shared.MockSubscriptionRepository;
import be.howest.adria.application.taskly.GetAllSubscriptions;
import be.howest.adria.application.taskly.GetAllSubscriptionsOutput;
import be.howest.adria.domain.Subscription;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GetAllSubscriptionsTest {

    private MockSubscriptionRepository mockSubscriptionRepository;
    private MockOutputPort<GetAllSubscriptionsOutput> outputPort;
    private GetAllSubscriptions getAllSubscriptions;

    @BeforeEach
    void setup() {
        mockSubscriptionRepository = new MockSubscriptionRepository();
        outputPort = new MockOutputPort<>();
        getAllSubscriptions = new GetAllSubscriptions(mockSubscriptionRepository, outputPort);
    }

    @Test
    void testExecute() {
        // Arrange
        Subscription subscription1 = new Subscription(1, "TypeA", "PlanA", 10, 100, "High", "Extra1", "Request1", "Support1", BigDecimal.valueOf(99.99));
        Subscription subscription2 = new Subscription(2, "TypeB", "PlanB", 20, 200, "Medium", "Extra2", "Request2", "Support2", BigDecimal.valueOf(199.99));

        mockSubscriptionRepository.addSubscription(subscription1);
        mockSubscriptionRepository.addSubscription(subscription2);

        // Act
        getAllSubscriptions.execute(null);

        // Assert
        GetAllSubscriptionsOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertEquals(2, result.getSubscriptions().size(), "Output should contain 2 subscriptions");
        assertEquals(subscription1, result.getSubscriptions().get(0), "First subscription should match");
        assertEquals(subscription2, result.getSubscriptions().get(1), "Second subscription should match");
    }

    @Test
    void testExecuteEmptyRepository() {
        // Act
        getAllSubscriptions.execute(null);

        // Assert
        GetAllSubscriptionsOutput result = outputPort.getOutput();
        assertNotNull(result, "Output should not be null");
        assertTrue(result.getSubscriptions().isEmpty(), "Output should contain no subscriptions");
    }
}
