package fr.pegus.database.civilisation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CivilisationRepository {
    
    private final Connection connection;

    public CivilisationRepository(Connection connection){
        this.connection = connection;
    }

    public CivilisationEntity create(String name) throws SQLException {

        String sql = """
            INSERT INTO civilisation(name)
            VALUES(?)
        """;

        try (PreparedStatement stmt = connection.prepareStatement(
            sql,
            Statement.RETURN_GENERATED_KEYS
        )) {

            stmt.setString(1, name);
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                keys.next();
                return new CivilisationEntity(
                    keys.getInt(1),
                    name
                );
            }
        }
    }

    public Optional<CivilisationEntity> findById(int id) throws SQLException {
        String sql = """
            SELECT id, name
            FROM civilisation
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return Optional.empty();
                }

                return Optional.of(
                    new CivilisationEntity(
                        rs.getInt("id"),
                        rs.getString("name")
                    )
                );
            }
        }
    }

    public Optional<CivilisationEntity> findByName(String name) throws SQLException {
        String sql = """
            SELECT id, name
            FROM civilisation
            WHERE name = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, name);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return Optional.empty();
                }

                return Optional.of(
                    new CivilisationEntity(
                        rs.getInt("id"),
                        rs.getString("name")
                    )
                );
            }
        }
    }

    public List<CivilisationEntity> findAll() throws SQLException {
        
        List<CivilisationEntity> list = new ArrayList<>();

        String sql = """
            SELECT id, name
            FROM civilisation
        """;

        try (
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                list.add(new CivilisationEntity(
                    rs.getInt("id"),
                    rs.getString("name")
                ));
            }
        }

        return list;
    }

    public boolean existsByName(String name) throws SQLException {

        String sql = """
            SELECT 1
            FROM civilisation
            WHERE name = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, name);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existsById(int id) throws SQLException {

        String sql = """
            SELECT 1
            FROM civilisation
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void deleteFromId(int id) throws SQLException {

        String sql = """
            DELETE FROM civilisation
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}