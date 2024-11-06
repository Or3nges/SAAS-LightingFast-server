package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;

import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

public class AdjustLightController implements Controller<Request> {

    private final UseCase<Void> adjustLight;

    public AdjustLightController(UseCase<Void> adjustLight) {
        this.adjustLight = adjustLight;
    }

    @Override
    public void handle(Request request) {
        adjustLight.execute(null);
    }
}

