package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.taskly.CreateOrderInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

public class CreateOrderController implements Controller<Request> {

    private final UseCase<CreateOrderInput> createOrderUseCase;

    public CreateOrderController(UseCase<CreateOrderInput> createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @Override
    public void handle(Request request) {
        JsonObject requestData = request.body().getJsonObject(null);

        // Extracting parameters from the JSON request
        double latitude = requestData.getJsonObject("location").getDouble("latitude");
        double longitude = requestData.getJsonObject("location").getDouble("longitude");
        String intensity = requestData.getString("intensity");
        int duration = requestData.getInteger("duration");

        // Creating input for the use case
        CreateOrderInput input = new CreateOrderInput(latitude, longitude, intensity, duration);

        // Executing the use case with the input
        createOrderUseCase.execute(input);
    }
}
