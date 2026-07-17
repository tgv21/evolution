package fr.pegus.database.tech;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class TechMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {

        String request = """
            CREATE TABLE IF NOT EXISTS tech (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                file_path TEXT NOT NULL UNIQUE
            );
            """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(request);
        }
    }
}