package fr.pegus.database.tech;

public class TechEntity {

    private final int id;
    private String filePath;

    public TechEntity(int id, String filePath) {
        this.id = id;
        this.filePath = filePath;
    }

    public int getId() {
        return id;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}