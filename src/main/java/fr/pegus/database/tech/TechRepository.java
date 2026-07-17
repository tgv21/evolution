package fr.pegus.database.tech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TechRepository {

    private final Connection connection;

    public TechRepository(Connection connection) {
        this.connection = connection;
    }

    public TechEntity create(String filePath) throws SQLException {

        String sql = """
            INSERT INTO tech(file_path)
            VALUES(?)
        """;

        try (PreparedStatement stmt = connection.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
        )) {

            stmt.setString(1, filePath);

            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {

                keys.next();

                return new TechEntity(
                    keys.getInt(1),
                    filePath
                );
            }
        }
    }

    public TechEntity findById(int id) throws SQLException {

        String sql = """
            SELECT *
            FROM tech
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public TechEntity findByFilePath(String filePath) throws SQLException {

        String sql = """
            SELECT *
            FROM tech
            WHERE file_path = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, filePath);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public List<TechEntity> findAll() throws SQLException {

        List<TechEntity> techs = new ArrayList<>();

        String sql = """
            SELECT *
            FROM tech
        """;

        try (
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {
                techs.add(map(rs));
            }
        }

        return techs;
    }

    public boolean exists(int id) throws SQLException {

        String sql = """
            SELECT 1
            FROM tech
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existsByFilePath(String filePath) throws SQLException {

        String sql = """
            SELECT 1
            FROM tech
            WHERE file_path = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, filePath);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void update(TechEntity tech) throws SQLException {

        String sql = """
            UPDATE tech
            SET file_path = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, tech.getFilePath());
            stmt.setInt(2, tech.getId());

            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {

        String sql = """
            DELETE FROM tech
            WHERE id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }

    private TechEntity map(ResultSet rs) throws SQLException {

        return new TechEntity(
            rs.getInt("id"),
            rs.getString("file_path")
        );
    }
}