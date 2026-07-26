package fr.pegus.database.civilisationresearch;

public class CivilisationResearchEntity {

    private int civilisationId;
    private String techPath;
    private int remainingMinutes;

    public CivilisationResearchEntity(
            int civilisationId,
            String techPath,
            int remainingMinutes
    ) {
        this.civilisationId = civilisationId;
        this.techPath = techPath;
        this.remainingMinutes = remainingMinutes;
    }

    public int getCivilisationId() {
        return civilisationId;
    }

    public String getTechPath() {
        return techPath;
    }

    public void setTechPath(String techPath) {
        this.techPath = techPath;
    }

    public int getRemainingMinutes() {
        return remainingMinutes;
    }

    public void setRemainingMinutes(int remainingMinutes) {
        this.remainingMinutes = remainingMinutes;
    }
}