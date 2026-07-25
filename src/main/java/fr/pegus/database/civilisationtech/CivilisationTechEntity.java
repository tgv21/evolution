package fr.pegus.database.civilisationtech;

public class CivilisationTechEntity {

    private final int civilisationId;
    private final String techPath;
    private boolean unlocked;

    public CivilisationTechEntity(int civilisationId, String techPath, boolean unlocked) {
        this.civilisationId = civilisationId;
        this.techPath = techPath;
        this.unlocked = unlocked;
    }

    public int getCivilisationId() {
        return civilisationId;
    }

    public String getTechPath() {
        return techPath;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    }
}