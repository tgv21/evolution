package fr.pegus.database;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    
    private static Database INSTANCE;

    public static Database getInstance() {

        File databaseFolder = new File("./databases");
        if(!databaseFolder.exists()) databaseFolder.mkdir();

        File databaseFile = new File(databaseFolder + "/database.db");
        if(!databaseFile.exists()){
            try {
                databaseFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Error during the creation of the database file");
            }
        }
        
        if(INSTANCE == null) INSTANCE = new Database("jdbc:sqlite:" + databaseFile.getAbsolutePath());
        return Database.INSTANCE;
    }

    private final Connection connection;

    private Database(String url) {
        Connection conn;
        try{
            conn = DriverManager.getConnection(url);
            this.connection = conn;
        } catch (SQLException e) {
            throw new DatabaseException("Fail during the creation of the connection to the database");
        }
    }

    public void migrate() {
        MigrationManager manager = new MigrationManager(this.connection);
        manager.migrate();
    }

    public Connection getConnection() {
        return this.connection;
    }
}
