package fr.pegus.database.player.services;

import java.sql.SQLException;
import java.util.UUID;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.PlayerRepository;

public class PlayerGet {
    
    public static PlayerEntity getFromUuid(UUID uuid){

        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());
        PlayerEntity entity;

        try{
            entity = repo.findByUuid(uuid);
        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }
}
