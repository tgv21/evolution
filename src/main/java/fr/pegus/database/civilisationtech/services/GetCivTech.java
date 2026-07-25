package fr.pegus.database.civilisationtech.services;

import java.sql.SQLException;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationRepository;
import fr.pegus.database.civilisationtech.CivilisationTechRepository;

public class GetCivTech {
    
    public static boolean hasUnlocked(int civilisationId, String filePath){
        
        CivilisationTechRepository civTechRepo = new CivilisationTechRepository(Database.getInstance().getConnection());
        CivilisationRepository civRepo = new CivilisationRepository(Database.getInstance().getConnection());

        Boolean unlocked;
        try{
            if(!civRepo.existsById(civilisationId)){
                throw new DatabaseException("There is no civilisation with this id");
            }
            unlocked = civTechRepo.isUnlocked(civilisationId, filePath);
        }catch (SQLException e){
            throw new DatabaseException("Internal error");
        }

        return unlocked;
    }
}
