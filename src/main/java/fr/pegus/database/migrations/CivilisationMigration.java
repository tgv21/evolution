package fr.pegus.database.migrations;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CivilisationMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {
        
        String request = """
            CREATE TABLE IF NOT EXISTS civilisation (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                type TEXT NOT NULL
            );
            """;
        
        Statement stmt = conn.createStatement();
        stmt.execute(request);
    }
}