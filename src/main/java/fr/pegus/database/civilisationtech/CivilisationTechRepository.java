package fr.pegus.database.civilisationtech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CivilisationTechRepository {

    private final Connection connection;

    public CivilisationTechRepository(Connection connection) {
        this.connection = connection;
    }

    public CivilisationTechEntity create(int civilisationId, int techId, boolean unlocked) throws SQLException {

        String sql = """
            INSERT INTO civilisation_tech(civilisation_id, tech_id, unlocked)
            VALUES(?, ?, ?)
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);
            stmt.setInt(2, techId);
            stmt.setBoolean(3, unlocked);

            stmt.executeUpdate();

            return new CivilisationTechEntity(
                civilisationId,
                techId,
                unlocked
            );
        }
    }

    public CivilisationTechEntity find(int civilisationId, int techId) throws SQLException {

        String sql = """
            SELECT *
            FROM civilisation_tech
            WHERE civilisation_id = ?
              AND tech_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);
            stmt.setInt(2, techId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public List<CivilisationTechEntity> findByCivilisation(int civilisationId) throws SQLException {

        List<CivilisationTechEntity> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM civilisation_tech
            WHERE civilisation_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }

        return list;
    }

    public List<CivilisationTechEntity> findByTech(int techId) throws SQLException {

        List<CivilisationTechEntity> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM civilisation_tech
            WHERE tech_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, techId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }

        return list;
    }

    public List<CivilisationTechEntity> findAll() throws SQLException {

        List<CivilisationTechEntity> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM civilisation_tech
        """;

        try (
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {
                list.add(map(rs));
            }
        }

        return list;
    }

    public boolean exists(int civilisationId, int techId) throws SQLException {

        String sql = """
            SELECT 1
            FROM civilisation_tech
            WHERE civilisation_id = ?
              AND tech_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);
            stmt.setInt(2, techId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void update(CivilisationTechEntity entity) throws SQLException {

        String sql = """
            UPDATE civilisation_tech
            SET unlocked = ?
            WHERE civilisation_id = ?
              AND tech_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setBoolean(1, entity.isUnlocked());
            stmt.setInt(2, entity.getCivilisationId());
            stmt.setInt(3, entity.getTechId());

            stmt.executeUpdate();
        }
    }

    public void delete(int civilisationId, int techId) throws SQLException {

        String sql = """
            DELETE FROM civilisation_tech
            WHERE civilisation_id = ?
              AND tech_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);
            stmt.setInt(2, techId);

            stmt.executeUpdate();
        }
    }

    private CivilisationTechEntity map(ResultSet rs) throws SQLException {

        return new CivilisationTechEntity(
            rs.getInt("civilisation_id"),
            rs.getInt("tech_id"),
            rs.getBoolean("unlocked")
        );
    }
}