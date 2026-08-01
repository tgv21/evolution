package fr.pegus.database.civilisationtech.services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.pegus.database.Database;
import fr.pegus.database.DatabaseException;
import fr.pegus.database.civilisation.CivilisationRepository;
import fr.pegus.database.civilisationtech.CivilisationTechEntity;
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

    public static List<CivilisationTechEntity> getLockedTechs(int civilisationId) {

        CivilisationTechRepository civTechRepo = new CivilisationTechRepository(Database.getInstance().getConnection());
        CivilisationRepository civRepo = new CivilisationRepository(Database.getInstance().getConnection());

        try {

            if (!civRepo.existsById(civilisationId)) {
                throw new DatabaseException("There is no civilisation with this id");
            }

            List<CivilisationTechEntity> lockedTechs = new ArrayList<>();

            for (CivilisationTechEntity tech : civTechRepo.findByCivilisation(civilisationId)) {
                if (!tech.isUnlocked()) {
                    lockedTechs.add(tech);
                }
            }

            return lockedTechs;

        } catch (SQLException e) {
            throw new DatabaseException("Internal error", e);
        }
    }
}
