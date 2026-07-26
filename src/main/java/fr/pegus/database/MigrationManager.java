package fr.pegus.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import fr.pegus.database.civilisation.CivilisationMigration;
import fr.pegus.database.civilisationresearch.CivilisationResearchMigration;
import fr.pegus.database.civilisationtech.CivilisationTechMigration;
import fr.pegus.database.player.PlayerMigration;

public class MigrationManager {

    private static final List<Class<? extends Migration>> migrationList = List.of(
        CivilisationMigration.class,
        PlayerMigration.class,
        CivilisationTechMigration.class,
        CivilisationResearchMigration.class
    );

    private final Connection conn;
    
    public MigrationManager(Connection conn){
        this.conn = conn;
    }

    public void migrate(){
        for (Class<? extends Migration> migrationClass : MigrationManager.migrationList) {
            try{
                Migration migration = migrationClass.getDeclaredConstructor().newInstance();
                migration.migrate(conn);
            }catch(SQLException e){
                System.err.println("Error while migration: " + migrationClass.getName());
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}