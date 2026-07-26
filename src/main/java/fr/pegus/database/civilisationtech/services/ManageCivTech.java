package fr.pegus.database.civilisationtech.services;

import java.io.File;
import java.sql.SQLException;

import fr.pegus.Main;
import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationEntity;
import fr.pegus.database.civilisation.CivilisationRepository;
import fr.pegus.database.civilisationtech.CivilisationTechRepository;

public class ManageCivTech {
    
    public static void createCivTechs(CivilisationEntity entity){

        CivilisationRepository civRepo = new CivilisationRepository(Database.getInstance().getConnection());
        CivilisationTechRepository repo = new CivilisationTechRepository(Database.getInstance().getConnection());
        
        try{
            if(!civRepo.existsById(entity.getId())){
                throw new DatabaseException("This objet represents no civilisation");
            }
            File techsFolder = new File(Main.pluginFolder, "techsFolder");
            if(!techsFolder.exists()) techsFolder.mkdirs();
            for(File file : techsFolder.listFiles()){
                if(!repo.existsByIds(entity.getId(), file.getName())){
                    repo.create(entity.getId(), file.getName(), false);
                }
            }
        }catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

    }

    public static void unlock(int civId, String techName){

        CivilisationTechRepository repo = new CivilisationTechRepository(Database.getInstance().getConnection());
        
        try{
            if(!repo.existsByIds(civId, techName)){
                throw new DatabaseException("No tech with this civ and name exists");
            }
            if(repo.isUnlocked(civId, techName)){
                throw new DatabaseException("This tech is already unlocked");
            }
            repo.unlock(civId, techName);
        }catch (SQLException e){
            throw new DatabaseException("Internal error");
        }
    }
}
