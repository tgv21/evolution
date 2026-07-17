package fr.pegus.database.civilisationtech;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class CivilisationTechMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {

        String request = """
            CREATE TABLE IF NOT EXISTS civilisation_tech (
                civilisation_id INTEGER NOT NULL,
                tech_id INTEGER NOT NULL,
                unlocked INTEGER NOT NULL,

                PRIMARY KEY (civilisation_id, tech_id),

                FOREIGN KEY (civilisation_id)
                    REFERENCES civilisation(id)
                    ON DELETE CASCADE,

                FOREIGN KEY (tech_id)
                    REFERENCES tech(id)
                    ON DELETE CASCADE
            );
            """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(request);
        }
    }
}