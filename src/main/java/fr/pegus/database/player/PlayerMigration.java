package fr.pegus.database.player;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class PlayerMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {

        String request = """
            CREATE TABLE IF NOT EXISTS player (
                uuid TEXT PRIMARY KEY,
                discord_id TEXT NOT NULL UNIQUE,
                civilisation_id INTEGER NOT NULL,
                life_count INTEGER NOT NULL,

                FOREIGN KEY (civilisation_id)
                    REFERENCES civilisation(id)
                    ON DELETE CASCADE
            );
            """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(request);
        }
    }
}