package fr.pegus.database.civilisationresearch;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class CivilisationResearchMigration implements Migration{

    @Override
    public void migrate(Connection conn) throws SQLException {
        
    String request = """
        CREATE TABLE IF NOT EXISTS civilisation_research (
            civilisation_id INTEGER PRIMARY KEY,
            tech_path TEXT NOT NULL,
            remaining_minutes INTEGER NOT NULL,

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
