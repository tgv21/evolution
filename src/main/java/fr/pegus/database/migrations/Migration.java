package fr.pegus.database.migrations;

import java.sql.Connection;
import java.sql.SQLException;

public interface Migration {
    public void migrate(Connection conn) throws SQLException;
}
