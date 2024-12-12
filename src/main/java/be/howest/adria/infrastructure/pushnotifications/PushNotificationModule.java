package be.howest.adria.infrastructure.pushnotifications;

import java.security.Key;
import java.util.logging.Logger;

import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDb;
import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDbImpl;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys.KeyPairJson;
import be.howest.adria.infrastructure.shared.utils.Config;
import nl.martijndwars.webpush.PushService;

public class PushNotificationModule {

    private static final Logger LOGGER = Logger.getLogger(PushNotificationModule.class.getName());

    public static void init(Config config) throws Exception {
        LOGGER.info("PushNotificationModule initializing");
        String vapidKeysPath = config.readSetting("pushnotifications.vapidkeys.path");
        LOGGER.info("Readed vapidKeysPath");
        KeyPairJson vapidKeys = VapidKeys.load(vapidKeysPath);
        LOGGER.info("Loaded vapidKeys");
        System.out.println(vapidKeys.publicKey);
        System.out.println(vapidKeys.privateKey);
        LOGGER.info("Creating pushService");
        PushService pushService = new PushService()
                .setSubject("mailto:your-email@example.com") // Challenge: this should be a configuration value
                .setPublicKey(vapidKeys.publicKey)
                .setPrivateKey(vapidKeys.privateKey);
        LOGGER.info("Created pushService");

        SubscriptionDb subscriptionDb =
                new SubscriptionDbImpl(config.readSetting("pushnotifications.subscriptions.db.path"));

        LOGGER.info("PushNotificationModule initializing");
        PushServer.initialize(pushService, subscriptionDb);
        LOGGER.info("PushNotificationModule initialized");
    }

    private PushNotificationModule() {}
}
