package be.howest.adria.infrastructure.pushnotifications;

import java.util.logging.Level;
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

    public static void init(Config config) throws PushNotificationException {
        try {
            String vapidKeysPath = config.readSetting("pushnotifications.vapidkeys.path");
            KeyPairJson vapidKeys = VapidKeys.load(vapidKeysPath);
            LOGGER.log(Level.INFO, vapidKeys.publicKey);
            LOGGER.log(Level.INFO, vapidKeys.privateKey);

            PushService pushService = new PushService()
                    .setSubject("mailto:your-email@example.com") // Challenge: this should be a configuration value
                    .setPublicKey(vapidKeys.publicKey)
                    .setPrivateKey(vapidKeys.privateKey);

            SubscriptionDb subscriptionDb =
                    new SubscriptionDbImpl(config.readSetting("pushnotifications.subscriptions.db.path"));

            PushServer.initialize(pushService, subscriptionDb);
        } catch (Exception e) {
            throw new PushNotificationException("Failed to initialize Push Notification Module", e);
        }
    }

    private PushNotificationModule() {}
}
