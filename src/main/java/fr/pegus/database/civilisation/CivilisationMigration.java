package fr.pegus.database.civilisation;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class CivilisationMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {
        
        String request = """
            CREATE TABLE IF NOT EXISTS civilisation (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL UNIQUE
            );
            """;
        
        Statement stmt = conn.createStatement();
        stmt.execute(request);

        request = """
            INSERT INTO civilisation(name)
            VALUES('pegusia')
        """;
        stmt.execute(request);
    }
}