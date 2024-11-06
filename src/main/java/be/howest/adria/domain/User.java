package be.howest.adria.domain;

import java.util.UUID;

public class User {
    private final UUID id;


    public User() {
        this.id = generateId();
    }

    public static User create() {
        return new User();
    }

    private UUID generateId() {
        return UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }
}
