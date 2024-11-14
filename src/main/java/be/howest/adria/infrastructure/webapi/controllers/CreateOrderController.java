package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.taskly.CreateOrderInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreateOrderController implements Controller<Request> {
    private static final Logger LOGGER = Logger.getLogger(CreateOrderController.class.getName());
    private final UseCase<CreateOrderInput> createOrderUseCase;

    public CreateOrderController(UseCase<CreateOrderInput> createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @Override
    public void handle(Request request) {
        LOGGER.log(Level.INFO, "Handling create order request");

        JsonObject requestData = request.body().getJsonObject(request.body().getString("operationId"));

        if (requestData == null) {
            LOGGER.log(Level.SEVERE, "Request data is null");
            throw new IllegalArgumentException("Request data cannot be null");
        }

        double latitude = requestData.getJsonObject("location").getDouble("latitude");
        double longitude = requestData.getJsonObject("location").getDouble("longitude");
        String intensity = requestData.getString("intensity");
        int duration = requestData.getInteger("duration");

        LocalDateTime startDateTime = LocalDateTime.now();
        LocalDateTime endDateTime = startDateTime.plus(duration, ChronoUnit.MINUTES);

        CreateOrderInput input = new CreateOrderInput(latitude, longitude, intensity, startDateTime, endDateTime);

        try {
            createOrderUseCase.execute(input);
            LOGGER.log(Level.INFO, "Order created successfully");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create order", e);
            throw new RuntimeException("Failed to create order", e);
        }
    }
}