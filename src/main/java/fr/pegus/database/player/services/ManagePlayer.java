package fr.pegus.database.player.services;

import java.sql.SQLException;
import java.util.UUID;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.player.PlayerEntity;
import fr.pegus.database.player.PlayerRepository;

public class ManagePlayer {

    public static PlayerEntity createPlayer(UUID uuid, String discord_id, CivilisationEntity civ){
        
        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());
        
        try {

            if(repo.exists(uuid)){
                throw new DatabaseException("A player with this id already exists");
            }

            if(repo.existsDiscordId(discord_id)){
                throw new DatabaseException("A player already pocesses this discord id");
            }

            repo.create(uuid, discord_id, civ.getId(), 2);
        } catch (SQLException e) {
            throw new DatabaseException("Internal error");
        }

        PlayerEntity entity;
        try{
            entity = repo.findByUuid(uuid);
        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return entity;
    }

    public static void deletePlayer(PlayerEntity entity){

        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());

        try{

            if(!repo.exists(entity.getUuid())){
                throw new DatabaseException("There is no player with this uuid");
            }

            repo.delete(entity.getUuid());

        } catch (SQLException e){
            throw new DatabaseException("Internal error");
        }
    }

    public static void killPlayer(UUID uuid){

        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());

        try{
            if(!repo.exists(uuid)){
                throw new DatabaseException("There is no player with this uuid");
            }
            repo.resetLifeCount(uuid);
        }catch (SQLException e){
            throw new DatabaseException("Internal error");
        }
    }

    public static void decrementLifeCount(UUID uuid){
        
        PlayerRepository repo = new PlayerRepository(Database.getInstance().getConnection());

        try{
            if(!repo.exists(uuid)){
                throw new DatabaseException("There is no player with this uuid");
            }
            repo.decrementLifeCount(uuid);
        }catch (SQLException e){
            throw new DatabaseException("Internal error");
        }
    }
}
