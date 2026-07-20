package fr.pegus.database.player;

import java.util.UUID;

public class PlayerEntity {

    private final UUID uuid;
    private String discordId;
    private Integer civilisationId;

    public PlayerEntity(UUID uuid, String discordId, Integer civilisationId) {
        this.uuid = uuid;
        this.discordId = discordId;
        this.civilisationId = civilisationId;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getDiscordId() {
        return discordId;
    }

    public Integer getCivilisationId() {
        return civilisationId;
    }

    public void setDiscordId(String discordId) {
        this.discordId = discordId;
    }

    public void setCivilisationId(Integer civilisationId) {
        this.civilisationId = civilisationId;
    }
}