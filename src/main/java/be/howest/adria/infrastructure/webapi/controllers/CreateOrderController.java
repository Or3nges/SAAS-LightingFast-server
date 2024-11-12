package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.taskly.CreateOrderInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class CreateOrderController implements Controller<Request> {

    private final UseCase<CreateOrderInput> createOrderUseCase;

    public CreateOrderController(UseCase<CreateOrderInput> createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @Override
    public void handle(Request request) {
        JsonObject requestData = request.body().getJsonObject(null);

        double latitude = requestData.getJsonObject("location").getDouble("latitude");
        double longitude = requestData.getJsonObject("location").getDouble("longitude");
        String intensity = requestData.getString("intensity");
        int duration = requestData.getInteger("duration");

        LocalDateTime startDateTime = LocalDateTime.now();
        LocalDateTime endDateTime = startDateTime.plus(duration, ChronoUnit.MINUTES);

        CreateOrderInput input = new CreateOrderInput(latitude, longitude, intensity, startDateTime, endDateTime);

        createOrderUseCase.execute(input);
    }
}