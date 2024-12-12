package be.howest.adria.main;


import be.howest.adria.infrastructure.persistence.PersistenceModule;
import be.howest.adria.infrastructure.pushnotifications.PushNotificationModule;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.shared.utils.Config;
import be.howest.adria.infrastructure.webapi.WebApiModule;
import be.howest.adria.main.factories.WebApiControllerFactory;

import java.util.logging.Logger;

public class Main {
  private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
  public static void main(String[] args) {
    try {
        LOGGER.info("Creating config");
      Config config = new Config("/config/config.properties");
        LOGGER.info("Completed/Created config");
        LOGGER.info("Executing PersistenceModule.init");
      PersistenceModule.init(config);
        LOGGER.info("Completed PersistenceModule.init");
        LOGGER.info("Executing PushNotificationModule.init");
      PushNotificationModule.init(config);
        LOGGER.info("Completed PushNotificationModule.init");
        LOGGER.info("Executing WebApiModule.init");
      WebApiModule.init(config,
              WebApiControllerFactory.instance()::createController,
              PushServer.instance());
        LOGGER.info("Completed WebApiModule.init");
    } catch (Exception e) {
      throw new IllegalStateException("Failed to initialize application", e);
    }
  }

  public static void tearDown() {
    WebApiModule.tearDown();
  }
}

