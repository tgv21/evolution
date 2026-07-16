package fr.pegus.database;

import java.sql.Connection;
import java.sql.SQLException;

public interface Migration {
    public void migrate(Connection conn) throws SQLException;
}