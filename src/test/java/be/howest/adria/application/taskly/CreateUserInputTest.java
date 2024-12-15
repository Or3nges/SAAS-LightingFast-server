package be.howest.adria.application.taskly;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class CreateUserInputTest {

    @Test
    void testCreateUserInputInstantiation() {
        // Arrange
        CreateUserInput createUserInput = new CreateUserInput();
        // Assert
        assertNotNull(createUserInput, "CreateUserInput instance should not be null");
    }
}