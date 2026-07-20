package fr.pegus.database.civilisationtech;

public class CivilisationTechEntity {

    private final int civilisationId;
    private final int techId;
    private boolean unlocked;

    public CivilisationTechEntity(int civilisationId, int techId, boolean unlocked) {
        this.civilisationId = civilisationId;
        this.techId = techId;
        this.unlocked = unlocked;
    }

    public int getCivilisationId() {
        return civilisationId;
    }

    public int getTechId() {
        return techId;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    }
}