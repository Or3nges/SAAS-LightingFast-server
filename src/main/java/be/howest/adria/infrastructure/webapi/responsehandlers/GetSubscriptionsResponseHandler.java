package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.taskly.GetAllSubscriptionsOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetSubscriptionsResponseHandler implements ResponseHandler<GetAllSubscriptionsOutput> {

    private final RoutingContext ctx;

    public GetSubscriptionsResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }


    @Override
    public void handle(GetAllSubscriptionsOutput data) {

    }
}

