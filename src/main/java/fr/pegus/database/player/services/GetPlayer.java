package fr.pegus.database.player.services;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.PlayerRepository;

public class GetPlayer {
    
    public static PlayerEntity getFromUuid(UUID uuid){

        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());
        PlayerEntity entity;

        try{
            if(!repo.exists(uuid)){
                throw new DatabaseException("There is no player with this id");
            }
            entity = repo.findByUuid(uuid);
        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }

    public static List<PlayerEntity> getAll(){
        
        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());
        List<PlayerEntity> list;

        try{
            list = repo.findAll();
        } catch(SQLException e){
            throw new DatabaseException("Internal error");
        }

        return list;
    }
}
