package fr.pegus.database.civilisationresearch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CivilisationResearchRepository {

    private final Connection connection;

    public CivilisationResearchRepository(Connection connection) {
        this.connection = connection;
    }

    public CivilisationResearchEntity create(
            int civilisationId,
            String techPath,
            int remainingMinutes
    ) throws SQLException {

        String sql = """
            INSERT INTO civilisation_research(
                civilisation_id,
                tech_path,
                remaining_minutes
            )
            VALUES(?, ?, ?)
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);
            stmt.setString(2, techPath);
            stmt.setInt(3, remainingMinutes);

            stmt.executeUpdate();

            return new CivilisationResearchEntity(
                civilisationId,
                techPath,
                remainingMinutes
            );
        }
    }

    public CivilisationResearchEntity findByCivilisation(int civilisationId)
            throws SQLException {

        String sql = """
            SELECT *
            FROM civilisation_research
            WHERE civilisation_id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public List<CivilisationResearchEntity> findAll()
            throws SQLException {

        List<CivilisationResearchEntity> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM civilisation_research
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

    public boolean existsByCivilisation(int civilisationId)
            throws SQLException {

        String sql = """
            SELECT 1
            FROM civilisation_research
            WHERE civilisation_id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void update(CivilisationResearchEntity entity)
            throws SQLException {

        String sql = """
            UPDATE civilisation_research
            SET tech_path = ?,
                remaining_minutes = ?
            WHERE civilisation_id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, entity.getTechPath());
            stmt.setInt(2, entity.getRemainingMinutes());
            stmt.setInt(3, entity.getCivilisationId());

            stmt.executeUpdate();
        }
    }

    public void decrementRemainingMinutes(int civilisationId)
            throws SQLException {

        String sql = """
            UPDATE civilisation_research
            SET remaining_minutes = remaining_minutes - 1
            WHERE civilisation_id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);

            stmt.executeUpdate();
        }
    }

    public void delete(int civilisationId)
            throws SQLException {

        String sql = """
            DELETE FROM civilisation_research
            WHERE civilisation_id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, civilisationId);

            stmt.executeUpdate();
        }
    }

    private CivilisationResearchEntity map(ResultSet rs)
            throws SQLException {

        return new CivilisationResearchEntity(
            rs.getInt("civilisation_id"),
            rs.getString("tech_path"),
            rs.getInt("remaining_minutes")
        );
    }
}