package be.howest.adria.domain;

import java.util.UUID;

public class User {
    private final UUID id;


    public User(UUID id) {
        this.id = generateId(id);
    }

    public static User create(UUID id) {
        return new User(id);
    }

    private UUID generateId(UUID id) {
        return UUID.nameUUIDFromBytes(("adriaID-" + id.toString()).getBytes());
    }

    public UUID getId() {
        return id;
    }
}
