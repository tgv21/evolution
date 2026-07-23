package fr.pegus.database.player;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import fr.pegus.database.Migration;

public class PlayerMigration implements Migration {

    @Override
    public void migrate(Connection conn) throws SQLException {
        
        String request = """
            CREATE TABLE IF NOT EXISTS player (
                uuid TEXT PRIMARY KEY,
                discord_id TEXT NOT NULL UNIQUE,
                civilisation_id INTEGER NOT NULL,

                FOREIGN KEY (civilisation_id) REFERENCES civilisation(id)
            );
            """;

        Statement stmt = conn.createStatement();
        stmt.execute(request);

        request = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES('ccece66b-ad52-430b-9620-3147134e647c', '641964930852978689', 1)
                """;
        stmt.execute(request);

        request = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES('e1d76f0e-3523-4ce2-9faf-a879dad37e53', '380796483655434240', 1)
                """;
        stmt.execute(request);

        request = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES('9ed52f9b-28b6-49d9-8f2b-708bb6e84191', '464468165251039242', 1)
        """;
        stmt.execute(request);

        request = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES('d4b47d8e-8e42-4cf9-8849-bf7a201ff353', '629703492642013225', 1)
        """;
        stmt.execute(request);

        request = """
            INSERT INTO player(uuid, discord_id, civilisation_id)
            VALUES('a1c33ae1-ae2a-4609-9253-9920ced372e6', '720626472280260698', 1)  
        """;

        stmt.execute(request);
    }
}
