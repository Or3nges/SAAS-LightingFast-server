package be.howest.adria.infrastructure.pushnotifications;

import java.security.Key;

import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDb;
import be.howest.adria.infrastructure.pushnotifications.database.SubscriptionDbImpl;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys;
import be.howest.adria.infrastructure.pushnotifications.server.VapidKeys.KeyPairJson;
import be.howest.adria.infrastructure.shared.utils.Config;
import nl.martijndwars.webpush.PushService;

public class PushNotificationModule {

    public static void init(Config config) throws Exception {
        String vapidKeysPath = config.readSetting("pushnotifications.vapidkeys.path");
        KeyPairJson vapidKeys = VapidKeys.load(vapidKeysPath);
        System.out.println(vapidKeys.publicKey);
        System.out.println(vapidKeys.privateKey);
        PushService pushService = new PushService()
                .setSubject("mailto:your-email@example.com") // Challenge: this should be a configuration value
                .setPublicKey(vapidKeys.publicKey)
                .setPrivateKey(vapidKeys.privateKey);

        SubscriptionDb subscriptionDb =
                new SubscriptionDbImpl(config.readSetting("pushnotifications.subscriptions.db.path"));

        PushServer.initialize(pushService, subscriptionDb);
    }

    private PushNotificationModule() {}
}
