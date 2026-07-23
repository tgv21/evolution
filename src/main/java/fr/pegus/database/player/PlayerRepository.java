package fr.pegus.database.player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlayerRepository {

    private final Connection connection;

    public PlayerRepository(Connection connection) {
        this.connection = connection;
    }

    public PlayerEntity create(UUID uuid, String discordId, int civilisationId) throws SQLException {

        String sql = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES(?, ?, ?)
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, uuid.toString());
            stmt.setString(2, discordId);
            stmt.setInt(3, civilisationId);

            stmt.executeUpdate();

            return new PlayerEntity(
                uuid,
                discordId,
                civilisationId
            );
        }
    }

    public PlayerEntity findByUuid(UUID uuid) throws SQLException {

        String sql = """
            SELECT *
            FROM player
            WHERE uuid = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, uuid.toString());

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public PlayerEntity findByDiscordId(String discordId) throws SQLException {

        String sql = """
            SELECT *
            FROM player
            WHERE discord_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, discordId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return null;
                }

                return map(rs);
            }
        }
    }

    public List<PlayerEntity> findAll() throws SQLException {

        List<PlayerEntity> players = new ArrayList<>();

        String sql = """
            SELECT *
            FROM player
        """;

        try (
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {
                players.add(map(rs));
            }
        }

        return players;
    }

    public boolean exists(UUID uuid) throws SQLException {

        String sql = """
            SELECT 1
            FROM player
            WHERE uuid = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, uuid.toString());

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean existsDiscordId(String discordId) throws SQLException{
        String sql = """
            SELECT 1
            FROM player
            WHERE discord_id = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, discordId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void update(PlayerEntity player) throws SQLException {

        String sql = """
            UPDATE player
            SET discord_id = ?,
                civilisation_id = ?
            WHERE uuid = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, player.getDiscordId());
            stmt.setInt(2, player.getCivilisationId());
            stmt.setString(3, player.getUuid().toString());

            stmt.executeUpdate();
        }
    }

    public void delete(UUID uuid) throws SQLException {

        String sql = """
            DELETE FROM player
            WHERE uuid = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, uuid.toString());

            stmt.executeUpdate();
        }
    }

    private PlayerEntity map(ResultSet rs) throws SQLException {

        return new PlayerEntity(
            UUID.fromString(rs.getString("uuid")),
            rs.getString("discord_id"),
            rs.getInt("civilisation_id")
        );
    }
}