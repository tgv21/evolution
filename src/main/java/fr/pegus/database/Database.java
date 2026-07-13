package fr.pegus.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    
    private static Database INSTANCE;

    public static Database getInstance(){
        if(INSTANCE == null) INSTANCE = new Database("jdbc:sqlite:database.db");
        return Database.INSTANCE;
    }

    private final Connection connection;

    private Database(String url){
        try (Connection conn = DriverManager.getConnection(url)) {
            this.connection = conn;
        } catch (SQLException e) {
            throw new DatabaseException("Fail during the creation of the connection to the database");
        }
    }

    public Connection getConnection(){
        return this.connection;
    }
}
