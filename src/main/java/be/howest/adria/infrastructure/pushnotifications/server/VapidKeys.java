package be.howest.adria.infrastructure.pushnotifications.server;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.security.Security;
import java.util.logging.Logger;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class VapidKeys {
    private static final Logger LOGGER = Logger.getLogger(VapidKeys.class.getName());

    static {
        LOGGER.info("Adding BouncyCastle as a Security Provider");
        Security.addProvider(new BouncyCastleProvider());
        LOGGER.info("BouncyCastle added as a Security Provider");
    }

    public static KeyPairJson load(String vapidKeysPath) {
        LOGGER.info("Loading VAPID keys from " + vapidKeysPath);
        File keysFile = new File(vapidKeysPath);
        LOGGER.info("VAPID keys file found: " + keysFile.getAbsolutePath());
        return loadKeys(keysFile);

    }

    private static KeyPairJson loadKeys(File keysFile) {
        LOGGER.info("Loading VAPID keys from " + keysFile.getAbsolutePath());
        Gson gson = new GsonBuilder().create();
        LOGGER.info("Created Gson instance");
        try (FileReader reader = new FileReader(keysFile)) {
            LOGGER.info("Reading VAPID keys from file: " + keysFile.getAbsolutePath());
            KeyPairJson keyPairJson = gson.fromJson(reader, KeyPairJson.class);
            if (keyPairJson == null) {
                LOGGER.severe("Failed to parse VAPID keys: keyPairJson is null");
                throw new IllegalArgumentException("Failed to parse VAPID keys: keyPairJson is null");
            }
            if (keyPairJson.publicKey == null || keyPairJson.privateKey == null) {
                LOGGER.severe("VAPID keys are incomplete: " + keyPairJson);
                throw new IllegalArgumentException("VAPID keys are incomplete: " + keyPairJson);
            }
            LOGGER.info("VAPID keys loaded successfully: " + keyPairJson);
            return keyPairJson;
        } catch (IOException e) {
            LOGGER.severe("Failed to read VAPID keys from file: " + e.getMessage());
            throw new IllegalArgumentException("Failed to read VAPID keys from file: " + keysFile.getAbsolutePath(), e);
        }
    }

    public static class KeyPairJson {
        public final String publicKey;
        public final String privateKey;

        public KeyPairJson(String publicKey, String privateKey) {
            this.publicKey = publicKey;
            this.privateKey = privateKey;
        }
    }

    private VapidKeys() {
    }
}

