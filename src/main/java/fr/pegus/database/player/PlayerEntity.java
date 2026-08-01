package fr.pegus.database.player;

import java.util.UUID;

public class PlayerEntity {

    private final UUID uuid;
    private String discordId;
    private Integer civilisationId;
    private int lifeCount;

    public PlayerEntity(UUID uuid, String discordId, Integer civilisationId, int lifeCount) {
        this.uuid = uuid;
        this.discordId = discordId;
        this.civilisationId = civilisationId;
        this.lifeCount = lifeCount;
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

    public int getLifeCount(){
        return lifeCount;
    }

    public void setDiscordId(String discordId) {
        this.discordId = discordId;
    }

    public void setCivilisationId(Integer civilisationId) {
        this.civilisationId = civilisationId;
    }

    public void setLifeCount(int lifeCount){
        this.lifeCount = lifeCount;
    }
}